
# UVa 11849 - CD

## Problem Description

Jack and Jill each own a collection of CDs. The goal of this problem is to determine how many CDs they both own. Each CD is identified by a unique catalog number, and both collections are already sorted in increasing order.

## Question 1

Write a solution that, for each CD of Jack's, checks every CD of Jill's for a match.

### Solution

My first solution uses two nested loops to compare every CD belonging to Jack with every CD belonging to Jill. Both collections are stored in integer arrays. Whenever two catalog numbers match, the counter is increased by one. After all comparisons are completed, the program prints the total number of matching CDs.

```java
for (int i = 0; i < N; i++) {
    for (int j = 0; j < M; j++) {
        if (jack[i] == jill[j]) {
            count++;
        }
    }
}
```

### Time and Space Complexity

- Comparison Time Complexity: O(N * M)
- Space Complexity: O(N + M)

The nested loops perform N * M comparisons, where N is the number of CDs Jack owns and M is the number of CDs Jill owns. Reading the input also takes O(N + M) time.

## Question 2

Explain what's wrong with this solution.

The problem with this solution is that it compares every CD belonging to Jack with every CD belonging to Jill, even though both collections are already sorted. This makes the solution inefficient when dealing with large collections.

For example, if Jack and Jill each own one million CDs, the program would have to perform one trillion comparisons. Although the solution produces the correct answer, it would likely exceed the time limit for large inputs.

## Question 3

Java's TreeSet is a binary search tree that stays balanced, where every add() or remove() operation is O(log n). In a few short sentences, sketch a better solution that uses a Java TreeSet.

A better solution would be to store all of Jack's CD catalog numbers in a Java TreeSet. Then, for each of Jill's CDs, use the contains() method to check whether the catalog number exists in Jack's TreeSet. If it exists, increase the counter by one.

Since adding and searching in a TreeSet take O(log n) time, this solution is much more efficient than comparing every possible pair of CDs.

### Time and Space Complexity

- Time Complexity: O((N + M) log(N + 2))
- Space Complexity: O(N)

Only Jack's collection needs to be stored because Jill's CDs can be checked as they are read.

## Question 4 - Extra Credit

Use the fact that Jack's and Jill's CDs are sorted to write the best solution using only arrays.

### Extra Credit Solution

For the extra-credit solution, I used two pointers to compare Jack's and Jill's sorted arrays. Both pointers start at index 0.

If the catalog numbers are equal, the counter is increased and both pointers move forward. If Jack's catalog number is smaller, Jack's pointer moves forward. Otherwise, Jill's pointer moves forward.

This process continues until one of the pointers reaches the end of its array.

```java
int i = 0;
int j = 0;
int count = 0;

while (i < N && j < M) {
    if (jack[i] == jill[j]) {
        count++;
        i++;
        j++;
    } else if (jack[i] < jill[j]) {
        i++;
    } else {
        j++;
    }
}
```

### Time and Space Complexity

- Time Complexity: O(N + M)
- Space Complexity: O(N + M)
- Additional Space for Comparisons: O(1)

The time complexity is O(N + M) because each pointer only moves forward through its array. Jack's pointer can move at most N times, and Jill's pointer can move at most M times.

This is the most time-efficient solution because it takes advantage of the sorted collections and avoids unnecessary comparisons. It also achieves the optimal running time because reading the input requires O(N + M) time.

## Complexity Comparison

| Solution | Time Complexity | Space Complexity |
|----------|-----------------|------------------|
| Nested Loops | O(N * M + N + M) | O(N + M) |
| TreeSet | O((N + M) log(N + 2)) | O(N) |
| Two Pointers | O(N + M) | O(N + M) |

## Folder Structure

```
CD/
├── Solution/
│   └── Main.java
├── Extra Credit/
│   └── Main.java
├── input.txt
└── README.md
```

## Sample Input

The original sample input provided in the problem was used to test both Java implementations.

```
3 3
1
2
3
1
2
4
0 0
```

## Expected Output

```
2
```

Jack and Jill both own CDs with catalog numbers 1 and 2, resulting in a total of two matching CDs.

## How to Compile and Run

Run the following commands from inside the CD folder using PowerShell.

### Solution

```powershell
cd Solution
javac Main.java
Get-Content ../input.txt | java Main
cd ..
```

### Extra Credit

```powershell
cd "Extra Credit"
javac Main.java
Get-Content ../input.txt | java Main
cd ..
```

## Actual Test Results

### Solution Output

```
2
```

### Extra Credit Output

```
2
```

| Implementation | Expected Output | Actual Output | Result |
|----------------|-----------------|---------------|--------|
| Solution | 2 | 2 | Passed |
| Extra Credit | 2 | 2 | Passed |

Both Java implementations successfully compiled and produced the correct output using the original sample input.

## Conclusion

This assignment demonstrates how different algorithms and data structures can solve the same problem with different levels of efficiency. The nested-loop solution produces the correct answer but performs unnecessary comparisons. Using a TreeSet improves the running time by allowing efficient searches.

However, the two-pointer solution is the best approach because the CD collections are already sorted. By taking advantage of this information, the solution achieves a linear running time of O(N + M).

## Testing Limitations

Both implementations passed the original sample test locally. Additional test cases were not used, and neither implementation has been verified by the UVa Online Judge. The TreeSet solution was explained conceptually rather than implemented, as requested in Question 3.

The Java implementations use Scanner for input, which simplifies input processing but may be slower than buffered input for very large collections.
