
# Exercise 6.13 - Binary Search Tree Removal

## Assignment Instructions

Illustrate what happens when we remove the values 3 and then 5 from the binary search tree in Figure 6.5.

## Solution Illustration

![Binary Search Tree Removal](IMG_1824.jpeg)

## Original Binary Search Tree

```text
               7
           /       \
          3         11
         / \       /  \
        1   5     9    13
           / \   /    /  \
          4   6 8    12  14
```

The original binary search tree contains 12 nodes.

## Removing 3

Node 3 has two children, so its in-order successor must be found.

1. Start at the root, node 7.
2. Move left to locate node 3.
3. Move right from node 3 to node 5.
4. Move left from node 5 to node 4.
5. Replace the value 3 with its in-order successor, 4.
6. Remove the original node containing 4.

### Tree After remove(3)

```text
               7
           /       \
          4         11
         / \       /  \
        1   5     9    13
             \   /    /  \
              6 8    12  14
```

The binary search tree now contains 11 nodes.

## Removing 5

After removing 3, node 5 has only one child, which is node 6.

1. Start at the root, node 7.
2. Move left to node 4.
3. Move right to locate node 5.
4. Remove node 5.
5. Connect node 6 directly to node 4.
6. Node 6 becomes the right child of node 4.

## Final Binary Search Tree

```text
               7
           /       \
          4         11
         / \       /  \
        1   6     9    13
                 /    /  \
                8    12  14
```

The final binary search tree contains 10 nodes.

## Removal Summary

| Operation | Number of Children | Replacement | Remaining Nodes |
| --- | ---: | ---: | ---: |
| Original tree | N/A | N/A | 12 |
| remove(3) | 2 | 4 | 11 |
| remove(5) | 1 | 6 | 10 |

## Binary Search Tree Removal Cases

There are three possible cases when removing a node from a binary search tree.

### Case 1: No Children

If the node is a leaf, it can be removed directly.

### Case 2: One Child

If the node has one child, the child replaces the removed node.

### Case 3: Two Children

If the node has two children, its value is replaced with the smallest value in its right subtree. The original successor node is then removed.

This exercise demonstrates Case 3 when removing node 3 and Case 2 when removing node 5.

## Time Complexity

The time complexity of removing an element from a binary search tree is O(h + 1), where h is the height of the tree.

| Tree Shape | Time Complexity |
| --- | --- |
| Balanced binary search tree | O(log n) |
| Worst-case binary search tree | O(n) |

The removal operation may require searching for the node and finding its in-order successor.

## Conclusion

After removing node 3, its value is replaced with 4 because 4 is its in-order successor.

After removing node 5, node 6 takes its position because it is the only remaining child of node 5.

Both removal operations preserve the binary search tree property. The remaining nodes maintain their correct ordering, and the final tree contains 10 nodes.

## Course Information

- Course: Data Structures
- Week: Week 7
- Chapter: Chapter 6 - Binary Trees
- Assignment: Exercise 6.13
- Textbook: Open Data Structures (Java)

## Reference

[Open Data Structures - Binary Search Trees](https://opendatastructures.org/ods-java/6_2_BinarySearchTree_Unbala.html)
