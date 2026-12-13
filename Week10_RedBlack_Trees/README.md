# Week 10 - Red-Black Trees

## Exercise 9.7

### Question

Why does the method remove(x) in the RedBlackTree implementation perform the assignment u.parent = w.parent? Shouldn't this already be done by the call to splice(w)?

### Answer

The reason this assignment is needed is because splice(w) only updates the parent of the replacement node if it is not nil. If the replacement node is nil, its parent is not updated.

When removing a black node from a red-black tree, the replacement node can become double-black, even if it is nil. The removeFixup(u) method needs to know the parent of that node so it can access its sibling and determine what rotations or color changes are needed to fix the tree.

If u is not nil, then splice(w) has already updated its parent, so the extra assignment is not really needed in that case. However, if u is nil, the assignment is necessary to make sure the fixup process works correctly.

Overall, the assignment u.parent = w.parent is there to make sure the parent is updated in both situations.
