
# Exercise 10.2 – Binary Heap Removal

## Description

This exercise demonstrates what happens when two consecutive remove operations are performed on the binary heap shown in Figure 10.3.

A binary min-heap maintains two properties:

- Every parent is smaller than or equal to its children.
- The tree must remain a complete binary tree.

When removing the root, the last element replaces the root and trickles down until the min-heap property is restored.

## Original Heap

Array representation:

[6, 9, 8, 17, 26, 50, 16, 19, 69, 32, 93, 55]

## First Removal – Remove 6

1. Remove the root containing 6.
2. Replace the root with 55, the last element.
3. Swap 55 with 8.
4. Swap 55 with 16.
5. The min-heap property is restored.

Resulting heap:

[8, 9, 16, 17, 26, 50, 55, 19, 69, 32, 93]

## Second Removal – Remove 8

1. Remove the root containing 8.
2. Replace the root with 93, the last element.
3. Swap 93 with 9.
4. Swap 93 with 17.
5. Swap 93 with 19.
6. The min-heap property is restored.

Final heap:

[9, 17, 16, 19, 26, 50, 55, 93, 69, 32]

## Time Complexity

- Removal: O(log n)
- Auxiliary space: O(1)

The removal operation takes O(log n) time because the replacement element may need to travel from the root to the bottom of the heap. A complete binary tree has a height of O(log n).

## Handwritten Solution

![Exercise 10.2](Exercise%2010.2.jpg)

## Conclusion

After performing both removal operations, the heap maintains its complete binary tree structure and satisfies the min-heap property. The final root is 9, which is the smallest remaining element.
