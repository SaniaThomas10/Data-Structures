# Exercise 7.2 – Treap Removal

## Problem Description

This exercise demonstrates how to remove nodes from a treap while maintaining both the binary search tree property and the min-heap priority property.

Starting with the original treap, I performed the following operations:

- remove(5)
- remove(7)

Each node is represented as [key, priority].

## Solution

To remove a node from a treap, the node is rotated downward until it becomes a leaf. When the node has two children, the child with the smaller priority is promoted.

### remove(5)

1. Locate [5, 11].
2. Perform a right rotation at [5, 11], promoting [4, 14].
3. Perform a left rotation at [5, 11], promoting [9, 17].
4. Perform a left rotation at [5, 11], promoting [7, 22].
5. Perform a left rotation at [5, 11], promoting [6, 42].
6. Remove [5, 11] once it becomes a leaf.

### remove(7)

1. Locate [7, 22].
2. Perform a right rotation at [7, 22], promoting [6, 42].
3. Perform a left rotation at [7, 22], promoting [8, 49].
4. Remove [7, 22] once it becomes a leaf.

## Final Treap

```text
                [3,1]
               /     \
           [1,6]    [4,14]
           /   \         \
       [0,9] [2,99]     [9,17]
                        /
                    [6,42]
                         \
                        [8,49]
```

## Time Complexity

- Expected removal time: O(log n)
- Worst-case removal time: O(n)
- Time per rotation: O(1)

The expected logarithmic running time assumes that priorities are assigned randomly.

## Conclusion

Both nodes were successfully removed from the treap. The rotations moved each target node downward until it became a leaf and could be removed. The final treap maintains both the binary search tree property and the min-heap priority property. The handwritten diagrams demonstrate each rotation and the final tree structure.