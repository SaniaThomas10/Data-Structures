
# Exercise 10.6 – MeldableHeap

## Description

This exercise demonstrates how elements are inserted into a MeldableHeap using the heap shown in Figure 10.4. Unlike a BinaryHeap, a MeldableHeap does not need to maintain a complete binary tree. Instead, it uses a randomized merge operation to insert elements while maintaining the min-heap property.

## Original Heap

```text
          4
        /   \
       9     8
      / \   / \
     17 26 50 16
    /      /
   19     55
```

## Part 1: add(17)

Coin flips: Heads, Tails, Tails

- Heads: Move left from 4 to 9.
- Tails: Move right from 9 to 26.
- Since 17 is smaller than 26, the new node containing 17 takes its position.
- Tails: Place 26 as the right child of the new node containing 17.

Resulting heap:

```text
          4
        /   \
       9     8
      / \   / \
     17 17 50 16
    /    \ /
   19    26 55
```

The heap contains two nodes with the value 17. Duplicate values are allowed in a MeldableHeap.

## Part 2: add(82)

Coin flips: Tails, Heads, Tails

- Tails: Move right from 4 to 8.
- Heads: Move left from 8 to 50.
- Tails: Move right from 50.
- Since the right child is empty, insert 82 at that position.

## Final Heap

```text
          4
        /   \
       9     8
      / \   / \
     17 17 50 16
    /    \ / \
   19   26 55 82
```

## Time Complexity

- Expected insertion time: O(log n)
- Worst-case insertion time: O(n)

The insertion operation uses the randomized merge method. The expected running time is logarithmic because the algorithm randomly chooses between the left and right subtrees.

## Conclusion

Both insertions successfully maintain the min-heap property because every parent is less than or equal to its children. Unlike a BinaryHeap, the MeldableHeap does not require a complete binary tree.

The handwritten solution demonstrates the coin flips, insertion paths, and resulting heap structures for both operations.
