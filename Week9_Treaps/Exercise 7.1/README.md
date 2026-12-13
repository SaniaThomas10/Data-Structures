# Exercise 7.1 – Treap Insertion

## Problem Description

This exercise demonstrates how to insert nodes into a treap while maintaining both the binary search tree property and the min-heap priority property.

Starting with the original treap, I performed the following operations:

- add(4.5, 7)
- add(7.5, 20)

Each node is represented as [key, priority].

## Solution

### add(4.5, 7)

1. Insert [4.5, 7] as the right child of [4, 14].
2. Perform a left rotation at [4, 14].
3. Perform a right rotation at [5, 11].
4. Stop because the priority of its parent [3, 1] is smaller than 7.

### add(7.5, 20)

1. Insert [7.5, 20] as the left child of [8, 49].
2. Perform a right rotation at [8, 49].
3. Perform a left rotation at [7, 22].
4. Stop because the priority of its parent [9, 17] is smaller than 20.

## Final Treap

```text
                 [3,1]
               /       \
           [1,6]       [4.5,7]
           /   \        /    \
       [0,9] [2,99] [4,14] [5,11]
                                \
                               [9,17]
                               /
                           [7.5,20]
                           /      \
                       [7,22]    [8,49]
                       /
                   [6,42]
```

## Time Complexity

- Expected insertion time: O(log n)
- Worst-case insertion time: O(n)
- Time per rotation: O(1)

The expected logarithmic running time assumes that priorities are assigned randomly.

## Conclusion

Both insertions were completed successfully. The rotations restored the min-heap priority property without violating the binary search tree property. The handwritten diagrams show the insertion process, rotations, and resulting treaps.