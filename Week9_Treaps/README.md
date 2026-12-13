# Problem 3: Every Binary Tree Is a Treap

## Part 1: Labeling a Binary Tree as a BST

To prove that any binary tree can be labeled as a binary search tree using n distinct keys, I used induction.

### Base Case

If the tree has zero nodes, it is already a valid BST. If it has one node, we can assign the only available key to the root. Since there are no children, the BST property is satisfied.

### Inductive Hypothesis

Assume that any binary tree with fewer than n nodes can be labeled with distinct keys to form a valid BST.

### Inductive Step

Suppose we have a binary tree with n nodes and k nodes in its left subtree.

First, I sort all the keys in increasing order. I assign the smallest k keys to the left subtree, the next smallest key to the root, and the remaining keys to the right subtree.

Using the inductive hypothesis, both subtrees can be labeled as valid BSTs. Since all the keys on the left are smaller than the root and all the keys on the right are larger than the root, the entire tree satisfies the BST property.

Therefore, by induction, any binary tree with n nodes can be labeled with n distinct keys to form a BST.

## Part 2: Labeling a Binary Tree as a Treap

A treap is a binary search tree that also follows the min-heap property based on priorities.

Using Part 1, we already know that any binary tree can be labeled as a BST. The only thing left to do is assign priorities.

I would assign priorities using a breadth-first traversal, starting with priority 1 at the root and increasing the priority by 1 for every node visited.

Since every parent is visited before its children, every parent will have a smaller priority than its children. This satisfies the min-heap property without changing the keys or the structure of the tree.

## Conclusion

Any binary tree can be turned into a treap by first assigning keys that satisfy the BST property and then assigning priorities that satisfy the min-heap property. Neither step requires changing the original structure of the tree.