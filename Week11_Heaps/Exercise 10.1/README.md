# Exercise 10.1 – Binary Heap Insertions

## Problem Description

Starting with the BinaryHeap shown in Figure 10.2 of Open Data Structures, illustrate what happens when the following operations are performed:

- add(7)
- add(3)

## Original Binary Heap

The original min-heap has the following array representation:

[4, 9, 6, 17, 26, 8, 16, 19, 69, 32, 93, 55, 50]

## Solution

### Operation 1: add(7)

The value 7 is inserted at the next available position in the heap, which is the left child of 16.

Since 7 is smaller than its parent, 7 and 16 are swapped. The new parent of 7 is 6. Since 7 is greater than 6, no additional swaps are needed.

The resulting heap is:

[4, 9, 6, 17, 26, 8, 7, 19, 69, 32, 93, 55, 50, 16]

### Operation 2: add(3)

The value 3 is inserted at the next available position, which is the right child of 7.

Since 3 is smaller than its parent, it must bubble up through the heap.

The following swaps occur:

1. Swap 3 with 7.
2. Swap 3 with 6.
3. Swap 3 with 4.

The value 3 becomes the new root because it is the smallest element in the heap.

The final heap is:

[3, 9, 4, 17, 26, 8, 6, 19, 69, 32, 93, 55, 50, 16, 7]

## Handwritten Solution

![Exercise 10.1 Handwritten Solution](Exercise%2010.1.jpg)

## Time Complexity

The add(x) operation has a time complexity of O(log n), excluding the cost of resizing the underlying array.

This is because the newly inserted element may need to bubble up from the bottom of the heap to the root. Since a binary heap is a complete binary tree, its height is O(log n).

For these operations:

- add(7) requires 1 swap.
- add(3) requires 3 swaps.

## Conclusion

Both insertion operations maintain the min-heap property and the complete binary tree structure. After inserting 7 and 3, the smallest element is 3, which becomes the root of the heap.
