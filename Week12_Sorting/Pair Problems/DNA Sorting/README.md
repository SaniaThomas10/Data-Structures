
# UVa 612 - DNA Sorting

## Problem

[DNA Sorting - UVa Online Judge](https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=8&page=show_problem&problem=553)

Time Limit: 3 seconds

The goal of this problem is to sort a collection of DNA strings based on their number of inversions rather than their alphabetical order.

An inversion occurs when a character appears before another character that is alphabetically smaller than it.

Each DNA string contains only the characters A, C, G, and T.

The problem has the following requirements:

- Each DNA string contains at most 50 characters.
- Each dataset contains at most 100 DNA strings.
- Strings must be sorted from the fewest inversions to the most inversions.
- Strings with equal inversion counts must remain in their original input order.
- A blank line must separate consecutive test cases.

## 1. Sorting Method

For this assignment, I decided to use merge-sort from Chapter 11 of Open Data Structures.

I chose merge-sort because it is an efficient and stable sorting algorithm. Stability is especially important for this problem because DNA strings with the same inversion count must remain in their original input order.

Merge-sort works by recursively dividing an array into two smaller arrays until each array contains only one element. It then merges the smaller arrays back together in sorted order.

Instead of comparing the DNA strings alphabetically, I modified the comparison to use the number of inversions in each string.

## 2. Counting Inversions

Before sorting the DNA strings, I calculate the number of inversions in each string.

I use two nested loops to compare each character with every character that appears after it.

If the first character is alphabetically greater than the second character, the inversion count is increased by one.

```java
public static int countInversions(String s) {

    int count = 0;

    for (int i = 0; i < s.length(); i++) {
        for (int j = i + 1; j < s.length(); j++) {

            if (s.charAt(i) > s.charAt(j)) {
                count++;
            }
        }
    }

    return count;
}
```

### Example

Consider the following DNA string:

GATC

The inversions are:

| Character Pair | Inversion |
|----------------|-----------|
| G, A | Yes |
| G, T | No |
| G, C | Yes |
| A, T | No |
| A, C | No |
| T, C | Yes |

Total inversions: 3

The greater the number of inversions, the more unsorted the DNA string is considered to be.

## 3. Implementation

I created a DNA class that stores both the original DNA sequence and its inversion count.

```java
static class DNA {

    String sequence;
    int inversions;

    DNA(String sequence) {
        this.sequence = sequence;
        this.inversions = countInversions(sequence);
    }
}
```

This allows the program to calculate the inversion count only once for each DNA string instead of recalculating it every time two strings are compared.

### Merge-Sort

I adapted the merge-sort algorithm from the textbook to work with an array of DNA objects.

```java
public static void mergeSort(DNA[] a) {

    if (a.length <= 1) {
        return;
    }

    DNA[] a0 = Arrays.copyOfRange(
            a, 0, a.length / 2);

    DNA[] a1 = Arrays.copyOfRange(
            a, a.length / 2, a.length);

    mergeSort(a0);
    mergeSort(a1);

    merge(a0, a1, a);
}
```

The algorithm divides the array into two halves, recursively sorts each half, and then merges them together.

### Merge Method

```java
public static void merge(DNA[] a0, DNA[] a1, DNA[] a) {

    int i0 = 0;
    int i1 = 0;

    for (int i = 0; i < a.length; i++) {

        if (i0 == a0.length) {

            a[i] = a1[i1++];

        } else if (i1 == a1.length) {

            a[i] = a0[i0++];

        } else if (a0[i0].inversions <= a1[i1].inversions) {

            a[i] = a0[i0++];

        } else {

            a[i] = a1[i1++];
        }
    }
}
```

The most important modification is the comparison between the inversion counts.

```java
a0[i0].inversions <= a1[i1].inversions
```

Using the less-than-or-equal-to operator ensures that when two DNA strings have the same inversion count, the string from the left subarray is selected first.

This preserves the original input order and makes the sorting algorithm stable.

## 4. Complexity Analysis

Let:

- n = length of each DNA string
- m = number of DNA strings

### Counting Inversions

The countInversions() method uses two nested loops to compare every possible pair of characters.

The total number of comparisons for one DNA string is:

n(n - 1) / 2

Therefore, counting the inversions in one DNA string takes O(n²) time.

Since there are m DNA strings, calculating all the inversion counts takes:

O(mn²)

### Merge-Sort

Merge-sort recursively divides the array of DNA objects into smaller arrays and merges them together.

Since the inversion counts have already been calculated, comparing two DNA objects takes O(1) time.

Sorting all m DNA objects takes:

O(m log m)

### Total Time Complexity

The total time complexity combines the time required to calculate the inversion counts and the time required to sort the DNA objects.

O(mn² + m log m)

| Operation | Time Complexity |
|-----------|-----------------|
| Reading DNA strings | O(mn) |
| Counting inversions for one string | O(n²) |
| Counting inversions for all strings | O(mn²) |
| Merge-sort | O(m log m) |
| Printing DNA strings | O(mn) |
| Total | O(mn² + m log m) |

### Space Complexity

The program stores m DNA objects, each containing a string of length n and its inversion count.

Merge-sort also requires additional arrays while dividing and merging the DNA objects.

| Component | Space Complexity |
|-----------|------------------|
| DNA strings | O(mn) |
| DNA objects | O(m) |
| Inversion counting auxiliary space | O(1) |
| Merge-sort auxiliary space | O(m) |
| Total storage | O(mn) |

The total space complexity, including the stored DNA strings, is O(mn).

## 5. Performance Analysis

According to the problem, the maximum length of a DNA string is 50 characters, and the maximum number of DNA strings in a dataset is 100.

The maximum number of character comparisons needed to calculate the inversions for one DNA string is:

50(50 - 1) / 2 = 1,225

For 100 DNA strings:

100 * 1,225 = 122,500 comparisons

Merge-sort requires at most 573 comparisons between DNA objects when sorting 100 elements.

Combined, this results in at most 123,073 character and inversion-count comparisons for a maximum-sized dataset.

Considering the relatively small input limits, I would expect this solution to run comfortably within the three-second time limit on a reasonably fast computer.

However, this is a theoretical performance estimate rather than a measured execution time.

## 6. Testing

I compiled and tested my implementation using the official sample input provided by UVa.

### Sample Input

```text
1

10 6
AACATGAAGG
TTTTGGCCAA
TTTGGCCAAA
GATCAGATTT
CCCGGGGGGA
ATCGATGCAT
```

### Expected Output

```text
CCCGGGGGGA
AACATGAAGG
GATCAGATTT
ATCGATGCAT
TTTTGGCCAA
TTTGGCCAAA
```

### Actual Output

```text
CCCGGGGGGA
AACATGAAGG
GATCAGATTT
ATCGATGCAT
TTTTGGCCAA
TTTGGCCAAA
```

### Testing Results

| Test | Result |
|------|--------|
| Java compilation | Passed |
| Sample input | Passed |
| Sorting by inversion count | Passed |
| Expected output comparison | Passed |
| Output formatting | Passed |

My program successfully compiled and produced the exact expected output.

The DNA strings were arranged from the fewest inversions to the most inversions.

## 7. Why I Chose Merge-Sort

| Sorting Algorithm | Time Complexity | Stable |
|-------------------|-----------------|--------|
| Merge-sort | O(m log m) | Yes |
| Heap-sort | O(m log m) | No |
| Quicksort | O(m log m) expected | No |
| Counting sort | O(m + k) | Yes, with a stable implementation |

I chose merge-sort because it provides guaranteed O(m log m) sorting time and can preserve the original ordering of DNA strings with equal inversion counts.

Heap-sort and the textbook's quicksort implementation are not naturally stable, so additional modifications would be needed to preserve the original input order.

Counting sort could also be used because inversion counts are limited to a known range. However, merge-sort provides a straightforward solution without requiring a counting array based on that range.

## Folder Structure

```text
Week12_Sorting/
└── Pair Problems/
    └── DNA Sorting/
        ├── Solution/
        │   └── Main.java
        ├── input.txt
        └── README.md
```

## How to Compile and Run

From inside the DNA Sorting folder, run:

```powershell
cd Solution
javac Main.java
cmd /c "java Main < ..\input.txt"
```

If already inside the Solution folder, run:

```powershell
javac Main.java
cmd /c "java Main < ..\input.txt"
```

## Conclusion

This exercise helped me understand how sorting algorithms can be modified to sort objects based on specific properties instead of their natural ordering.

Instead of sorting the DNA strings alphabetically, I calculated the number of inversions in each string and used those values to determine their ordering.

Using merge-sort allowed me to efficiently sort the DNA strings while preserving the original input order when inversion counts were equal.

The total time complexity of my solution is O(mn² + m log m), and the total space complexity, including the stored DNA strings, is O(mn).

Overall, my implementation successfully compiled and produced the exact expected output when tested using the official sample input.
