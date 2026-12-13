
# Exercise 6.12 - Binary Search Tree Insertion

## Assignment Instructions

Illustrate what happens when we add the values 3.5 and then 4.5 to the binary search tree in Figure 6.5.

## Solution Illustration

![Binary Search Tree Insertion](IMG_1823.jpeg)

## Adding 3.5

Starting at the root:

1. 3.5 is less than 7, so move left.
2. 3.5 is greater than 3, so move right.
3. 3.5 is less than 5, so move left.
4. 3.5 is less than 4, so move left.
5. Insert 3.5 as the left child of 4.

## Adding 4.5

Starting at the root:

1. 4.5 is less than 7, so move left.
2. 4.5 is greater than 3, so move right.
3. 4.5 is less than 5, so move left.
4. 4.5 is greater than 4, so move right.
5. Insert 4.5 as the right child of 4.

## Final Binary Search Tree

```text
               7
           /       \
          3         11
         / \       /  \
        1   5     9    13
           / \   /    /  \
          4   6 8    12  14
         / \
       3.5  4.5
```

## Time Complexity

The time complexity of inserting an element into a binary search tree is O(h + 1), where h is the height of the tree.

For a balanced binary search tree, insertion takes O(log n) time. In the worst case, insertion takes O(n) time.

## Conclusion

After inserting both values, 3.5 becomes the left child of node 4, and 4.5 becomes the right child of node 4.

All existing nodes remain in their original positions, and the binary search tree property is preserved.

## Course Information

- Course: Data Structures
- Week: Week 7
- Chapter: Chapter 6 - Binary Trees
- Assignment: Exercise 6.12
- Textbook: Open Data Structures (Java)
