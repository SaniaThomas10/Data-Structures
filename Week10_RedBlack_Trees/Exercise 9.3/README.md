
# Exercise 9.3 - RedBlackTree Removal

## Problem

Illustrate the removal of 11, then 9, then 5 on the RedBlackTree in Figure 9.11.

## My Solution

For this exercise, I started with the original red-black tree from Figure 9.11 instead of using the resulting tree from Exercise 9.2. I drew each removal on my whiteboard and showed how the tree changed after each operation.

### Removing 11

I first removed 11. Since 11 was a red leaf node, I was able to remove it without performing any rotations or changing the colors of the other nodes.

### Removing 9

Next, I removed 9. Unlike 11, node 9 was black, so removing it affected the black height of the tree.

After fixing the subtree, node 8 became black and node 7 became its red left child. This restored the red-black tree properties.

### Removing 5

Finally, I removed 5, which was also a black leaf node. This removal required rotations and color changes to maintain the red-black tree properties.

I performed flipRight(4), followed by the remaining fixup operations. After the fixup, node 2 became the black parent of nodes 1 and 4. Node 3 became the red left child of node 4.

The right subtree remained unchanged during this removal.

## Illustration

![Exercise 9.3](Exercise%209.3.jpeg)

## Conclusion

This exercise helped me understand why removing a black node can be more complicated than removing a red node. Removing 11 was straightforward, while removing 9 and 5 required additional steps to maintain the tree's properties.

Drawing the operations individually helped me visualize how rotations and color changes work together to keep a red-black tree balanced.
