
# RadixSort on Integers

## Problem

1. Modify radixSort() to sort an array of n numbers between 0 and 999. Treat the numbers as decimal instead of binary.
2. What is the complexity of your algorithm? Explain.

## 1. Modified RadixSort Algorithm

For this exercise, I modified the radixSort() algorithm to work with decimal digits instead of binary digits.

Since all the numbers are between 0 and 999, each number contains a maximum of three decimal digits. This means the algorithm only needs three passes to completely sort the array.

The three passes are:

1. Sort by the ones digit.
2. Sort by the tens digit.
3. Sort by the hundreds digit.

During each pass, the algorithm uses counting sort to arrange the numbers according to their current digit.

The counting array has a size of 10 because there are only 10 possible decimal digits, ranging from 0 to 9.

The algorithm starts with the least significant digit and works toward the most significant digit. Counting sort must be stable so that numbers with the same current digit maintain their ordering from the previous pass.

## Implementation

```java
public static int[] radixSort(int[] a) {

    int[] b = null;

    for (int p = 1; p <= 100; p *= 10) {

        int[] c = new int[10];
        b = new int[a.length];

        // Count occurrences of each digit
        for (int i = 0; i < a.length; i++) {
            c[(a[i] / p) % 10]++;
        }

        // Calculate cumulative counts
        for (int i = 1; i < 10; i++) {
            c[i] += c[i - 1];
        }

        // Place elements in sorted order
        for (int i = a.length - 1; i >= 0; i--) {
            b[--c[(a[i] / p) % 10]] = a[i];
        }

        a = b;
    }

    return b;
}
```

## Changes to the Original Algorithm

| Original RadixSort | Modified RadixSort |
|--------------------|--------------------|
| Uses binary digits | Uses decimal digits |
| Uses bit shifting and masking | Uses division and modulo |
| Counting array based on powers of 2 | Counting array of size 10 |
| Number of passes depends on bit length | Exactly three passes |
| Processes binary digit groups | Processes ones, tens, and hundreds |

The following expression is used to extract each decimal digit:

```java
(a[i] / p) % 10
```

For example, if the number is 472:

| Value of p | Calculation | Extracted Digit |
|------------|-------------|-----------------|
| 1 | (472 / 1) % 10 | 2 |
| 10 | (472 / 10) % 10 | 7 |
| 100 | (472 / 100) % 10 | 4 |

The algorithm also processes the input array backward when placing elements into the output array. This preserves the relative ordering of numbers with equal digits and ensures that the counting sort remains stable.

## Example Execution

Original array:

```text
[329, 457, 657, 839, 436, 720, 355]
```

### Pass 1: Sort by the Ones Digit

```text
[720, 355, 436, 457, 657, 329, 839]
```

### Pass 2: Sort by the Tens Digit

```text
[720, 329, 436, 839, 355, 457, 657]
```

### Pass 3: Sort by the Hundreds Digit

```text
[329, 355, 436, 457, 657, 720, 839]
```

After the third pass, the entire array is sorted in ascending order.

## 2. Complexity Analysis

### Time Complexity

Let n represent the number of elements in the input array.

During each pass, the algorithm performs the following operations:

| Operation | Time Complexity |
|-----------|-----------------|
| Initialize counting array | O(10) |
| Initialize output array | O(n) |
| Count occurrences of each digit | O(n) |
| Calculate cumulative counts | O(10) |
| Place elements into the output array | O(n) |
| Total per pass | O(n + 10) |

Since the numbers are between 0 and 999, the algorithm performs exactly three passes regardless of the size of the input array.

The total time complexity is:

```text
T(n) = O(3(n + 10))
     = O(3n + 30)
     = O(n)
```

Therefore, the time complexity of the modified radix-sort algorithm is O(n).

The algorithm has linear time complexity because the number of decimal digits is fixed. Even if the number of elements increases, the algorithm still only performs three passes through the array.

### Space Complexity

The algorithm uses an additional output array of size n and a counting array of size 10.

```text
S(n) = O(n + 10)
     = O(n)
```

Therefore, the auxiliary space complexity is O(n).

### Complexity Summary

| Complexity | Result |
|------------|--------|
| Best-Case Time Complexity | O(n) |
| Average-Case Time Complexity | O(n) |
| Worst-Case Time Complexity | O(n) |
| Auxiliary Space Complexity | O(n) |
| Number of Passes | 3 |
| Stable | Yes |
| In-Place | No |

Unlike comparison-based sorting algorithms, radix-sort does not directly compare numbers to determine their ordering. Instead, it sorts numbers according to their individual digits.

Because the range of numbers is limited to 0 through 999, radix-sort can achieve linear time complexity.

## Testing

The Main.java file contains a test array that is used to demonstrate the modified radix-sort algorithm.

### Test Input

```text
[329, 457, 657, 839, 436, 720, 355]
```

### Expected Output

```text
Original: [329, 457, 657, 839, 436, 720, 355]
Sorted: [329, 355, 436, 457, 657, 720, 839]
```

The expected result demonstrates how the algorithm sorts the numbers in ascending order after processing all three decimal digit positions.

## Folder Structure

```text
Week12_Sorting/
└── RadixSort/
    ├── Main.java
    └── README.md
```

## How to Compile and Run

From inside the RadixSort folder, run the following commands:

```powershell
javac Main.java
java Main
```

## Conclusion

This exercise helped me understand how radix-sort can be modified to work with different number systems.

Instead of using binary digits, I modified the algorithm to extract decimal digits using division and modulo. Since the numbers are limited to a range of 0 to 999, the algorithm only needs three passes to completely sort the array.

The modified algorithm has a time complexity of O(n) and a space complexity of O(n).

This makes radix-sort an efficient sorting algorithm when working with integers that have a limited number of digits. It also demonstrates how a non-comparison-based sorting algorithm can achieve better time complexity than comparison-based sorting algorithms such as merge-sort, heap-sort, and quicksort under the appropriate conditions.
