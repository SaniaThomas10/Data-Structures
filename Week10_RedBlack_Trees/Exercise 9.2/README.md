
# Exercise 9.2 - RedBlackTree Addition

## Problem

Illustrate the addition of 13, then 3.5, then 3.3 on the RedBlackTree in Figure 9.11.

## My Solution

I started by drawing the original red-black tree from Figure 9.11 on my whiteboard. I used black and red markers to distinguish the colors of each node.

### Adding 13

I first added 13 as the right child of 12. Since 12 is black and already has a red left child, I did not need to perform any rotations or change the colors of the existing nodes.

### Adding 3.5

Next, I added 3.5 as the right child of 3. This created a right-leaning red link that needed to be fixed. I performed flipLeft(3), which made 3.5 the black parent and 3 its red left child.

### Adding 3.3

Finally, I added 3.3 as the right child of 3. Since both 3 and 3.3 were red, this created a red-red violation.

To fix this, I performed flipLeft(3), followed by flipRight(3.5). This resulted in 3.3 becoming the black parent of 3 and 3.5, which are both red.

## Illustration

![Exercise 9.2](Exercise%209.2.jpeg)

## Conclusion

This exercise helped me better understand how a red-black tree maintains its properties when new values are added. Drawing each step made it easier to see when rotations and color changes were necessary and how they affected the structure of the tree.
