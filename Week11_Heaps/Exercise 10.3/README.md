
# Exercise 10.3 – BinaryHeap remove(i)

## Problem Statement

Implement the remove(i) method that removes the value stored in a[i] in a BinaryHeap. This method should run in O(log n) time. Next, explain why this method is not likely to be useful.

## Implementation

The original BinaryHeap removes the minimum element stored at the root. For this exercise, I modified the BinaryHeap to allow the removal of an element at any valid index.

The remove(i) method works as follows:

1. Check whether the index is valid.
2. Save the value stored at index i.
3. Replace the removed element with the last element in the heap.
4. Decrease the size of the heap.
5. If the replacement element is smaller than its parent, perform bubbleUp(i).
6. Otherwise, perform trickleDown(i).
7. Return the removed value.

Both bubbleUp and trickleDown are necessary because replacing an arbitrary element can violate the min-heap property in either direction.

## Modified Method

```java
public T remove(int i) {
    if (i < 0 || i >= n) {
        throw new IndexOutOfBoundsException(
            "Invalid heap index: " + i
        );
    }

    T x = a[i];

    a[i] = a[n - 1];

    n--;
    a[n] = null;

    if (i < n) {
        if (i > 0 &&
            c.compare(a[i], a[parent(i)]) < 0) {

            bubbleUp(i);

        } else {
            trickleDown(i);
        }
    }

    return x;
}
```

## Example 1 – Remove Root

Original heap:

[2, 5, 7, 10, 12, 9, 8]

Operation:

remove(0)

Removed value: 2

Updated heap:

[5, 8, 7, 10, 12, 9]

The last element, 8, replaces the root and trickles down until the min-heap property is restored.

## Example 2 – Remove Middle Element

Original heap:

[2, 5, 7, 10, 12, 9, 8]

Operation:

remove(1)

Removed value: 5

Updated heap:

[2, 8, 7, 10, 12, 9]

No additional swaps are necessary because the heap property is already satisfied.

## Example 3 – Bubble Up

Original heap:

[1, 10, 2, 20, 30, 3, 4]

Operation:

remove(3)

Removed value: 20

Updated heap:

[1, 4, 2, 10, 30, 3]

The replacement element, 4, is smaller than its parent, 10. Therefore, bubbleUp is performed.

## Example 4 – Trickle Down

Original heap:

[1, 3, 2, 7, 8, 5, 10]

Operation:

remove(1)

Removed value: 3

Updated heap:

[1, 7, 2, 10, 8, 5]

The replacement element, 10, is larger than its children. Therefore, trickleDown is performed.

## Time Complexity

| Operation | Time Complexity |
|-----------|-----------------|
| Access element at index i | O(1) |
| Replace with last element | O(1) |
| Decrease heap size | O(1) |
| bubbleUp(i) | O(log n) |
| trickleDown(i) | O(log n) |
| remove(i) | O(log n) |
| Auxiliary space | O(1) |

A binary heap is a complete binary tree with a height of O(log n). Since the replacement element only needs to travel along one path in the tree, restoring the heap property takes at most O(log n) time.

Therefore, the worst-case time complexity of remove(i) is O(log n).

Array shrinking was intentionally omitted because resizing the array could require O(n) time during an individual removal. As a result, the allocated array capacity is retained after elements are removed.

## Why Is This Method Not Likely to Be Useful?

Although remove(i) runs in O(log n) time, it requires knowing the exact index of the element being removed.

A binary heap is not completely sorted. It only guarantees that each parent is smaller than or equal to its children. Therefore, finding the index of a specific value may require searching through the entire heap.

Finding the index takes O(n) time in the worst case, while removing the element takes O(log n) time.

Overall time complexity:

O(n) + O(log n) = O(n)

Another issue is that the positions of elements frequently change during insertion and removal operations. An index that previously stored a particular value may no longer contain that value after another operation.

Because of these limitations, binary heaps are more useful for efficiently accessing and removing the minimum element than removing arbitrary values.

However, remove(i) can still be useful when the index is already known or when an additional data structure is used to track element positions.

## Testing

The Main.java program tests the following cases:

| Test | Result |
|------|--------|
| Remove root | PASS |
| Remove middle element | PASS |
| Remove last element | PASS |
| Removal requiring bubbleUp | PASS |
| Removal requiring trickleDown | PASS |
| Remove single element | PASS |
| Duplicate values | PASS |
| Negative values | PASS |
| Invalid indices | PASS |
| Empty heap | PASS |

The program also performs randomized removal tests using increasingly large heaps.

During each randomized test, elements are inserted into the heap, and random valid indices are selected for removal until the heap becomes empty.

The program verifies that the correct values are removed, periodically checks the min-heap property, and confirms that no elements are lost or duplicated.

## Performance Results

| Initial Heap Size | Total Removal Time (ms) | Final Heap Size | Result |
|------------------:|------------------------:|----------------:|--------|
| 10,000 | 15.7129 | 0 | PASS |
| 20,000 | 5.7804 | 0 | PASS |
| 40,000 | 8.2643 | 0 | PASS |
| 80,000 | 21.2726 | 0 | PASS |
| 160,000 | 40.0041 | 0 | PASS |

All five randomized tests successfully removed every element while maintaining the min-heap property at the validation points.

The total removal time generally increases as the initial heap size increases. The smaller tests do not follow a perfectly consistent pattern because of factors such as JVM warm-up, just-in-time compilation, and system activity.

The recorded times measure the removal operations and exclude heap validation and sorting of the reference values.

These results represent a single execution and do not independently prove the theoretical time complexity.

## Test Summary

```text
================================
Test Summary
================================
Passed: 32
Failed: 0
Total: 32
```

All 27 individual checks and five large randomized tests passed successfully.

## Files

- BinaryHeap.java: Modified binary heap implementation containing remove(i).
- Main.java: Correctness and performance testing program.
- README.md: Explanation, complexity analysis, and testing results.

The BinaryHeap implementation is a standalone adaptation of the Open Data Structures Java implementation.

## How to Compile and Run

```bash
javac BinaryHeap.java Main.java
java -cp . Main
```

## Conclusion

For this exercise, I successfully implemented the remove(i) method for a BinaryHeap. The method removes an element at any valid index and restores the min-heap property using either bubbleUp or trickleDown.

The implementation achieves O(log n) worst-case removal time and uses O(1) auxiliary space.

All 32 tests passed, including randomized tests containing up to 160,000 elements.

Although the method is efficient when the index is known, locating a specific element in a binary heap can take O(n) time, which limits the usefulness of arbitrary removal.
