
# Exercise 9.10 - Merging Red-Black Trees

## Problem

Suppose you have two red-black trees T1 and T2 that have the same black height, h, and such that the largest key in T1 is smaller than the smallest key in T2. Show how to merge T1 and T2 into a single red-black tree in O(h) time.

## My Solution

For this exercise, I created a MergeRedBlackTree class that extends the RedBlackTree implementation from the textbook.

Instead of adding every element from the second tree into the first tree individually, I wanted to take advantage of the fact that both trees have the same black height and that every key in T1 is smaller than every key in T2.

I started by finding the largest key in T1 and removing it. This key is then used as a connecting node between the two trees.

After removing the key, I checked the black heights again because removing a node can decrease the black height of a red-black tree.

There are two possible situations:

- If the black heights are still equal, I make the connecting node black and use it as the new root, with T1 as its left subtree and T2 as its right subtree.
- If the black height of T1 decreases, I move down the left side of T2 until I find a black subtree with a matching black height. I then connect the trees using a red node and call addFixup() to restore the red-black tree properties.

Once the merge is complete, T1 contains all the elements from both trees, and T2 becomes empty.

## Time Complexity

The merge operation runs in O(h) time.

| Operation | Time Complexity |
|-----------|-----------------|
| Calculate black heights | O(h) |
| Find the largest key in T1 | O(h) |
| Find the smallest key in T2 | O(h) |
| Remove the largest key | O(h) |
| Find the matching subtree | O(h) |
| Connect the trees | O(1) |
| Restore red-black tree properties | O(h) |
| Total | O(h) |

Since the height of a red-black tree is at most twice its black height, each of these operations takes at most O(h) time.

Adding these operations together still gives an overall time complexity of O(h).

The merge also uses O(1) additional space because it reuses the existing nodes instead of creating an entirely new tree.

## Testing

To test my implementation, I created two red-black trees with matching black heights and different ranges of keys.

I tested empty trees, single-node trees, small trees, and larger trees containing up to 160,000 elements each.

After each merge, the program checked:

- Whether the resulting tree maintained the red-black tree properties.
- Whether the merged tree contained the correct number of elements.
- Whether all the original keys were present and in the correct order.
- Whether the second tree was empty after the merge.

I also measured how long each merge operation took using System.nanoTime().

## Actual Test Results

| Elements Per Tree | Black Height | Merged Size | Time (ms) | Result |
|-------------------|--------------|-------------|-----------|--------|
| 0 | 0 | 0 | 0.004800 | Passed |
| 1 | 1 | 2 | 0.105300 | Passed |
| 3 | 1 | 6 | 0.024500 | Passed |
| 10 | 3 | 20 | 0.015400 | Passed |
| 1,000 | 9 | 2,000 | 0.382500 | Passed |
| 10,000 | 12 | 20,000 | 0.152300 | Passed |
| 20,000 | 13 | 40,000 | 0.043800 | Passed |
| 40,000 | 14 | 80,000 | 0.042100 | Passed |
| 80,000 | 15 | 160,000 | 0.031400 | Passed |
| 160,000 | 16 | 320,000 | 0.060900 | Passed |

## Randomized Testing

In addition to the regular tests, I generated 10,000 random pairs of red-black trees. The insertion order was randomized to create trees with different structures.

Since the exercise requires both trees to have the same black height, the program skipped pairs that did not meet this requirement.

### Randomized Results

- Randomly generated tree pairs: 10,000
- Pairs with matching black heights: 4,379
- Pairs skipped: 5,621
- Successful randomized merges: 4,379
- Failed randomized merges: 0

### Overall Results

- Regular tests passed: 10
- Randomized tests passed: 4,379
- Total tests passed: 4,389
- Total failed tests: 0

All the eligible test cases passed successfully.

## Performance Analysis

One thing I noticed from my results was that the merge times did not increase significantly as the number of elements increased.

For example, merging two trees containing 10,000 elements each took 0.152300 milliseconds, while merging two trees containing 160,000 elements each took only 0.060900 milliseconds.

Even though the number of elements increased by 16 times, the black height only increased from 12 to 16.

This makes sense because the merge operation depends on the height of the trees rather than the total number of elements.

The execution times were not completely consistent, which could be caused by JVM warm-up, memory management, or other processes running on my computer. The results are consistent with an efficient merge operation, but the theoretical analysis is what establishes the O(h) running time.

## Folder Structure

```text
Exercise 9.10/
├── ods/
│   ├── BinaryTree.java
│   ├── BinarySearchTree.java
│   ├── RedBlackTree.java
│   ├── DefaultComparator.java
│   ├── SSet.java
│   └── MergeRedBlackTree.java
├── Main.java
└── README.md
```

## How to Compile and Run

From inside the Exercise 9.10 folder, run the following commands:

```powershell
javac Main.java ods/*.java
java Main
```

## Implementation Notes

I used simplified versions of the supporting textbook classes while keeping the core red-black tree operations.

Both trees share the same nil sentinel node. This allows the existing nodes to be connected without having to go through the entire tree and update every reference to nil.

The merge is destructive, meaning that the second tree becomes empty after its elements are transferred into the first tree.

During compilation, I received a deprecated API warning from BinaryTree.java. However, this did not prevent the program from compiling or running successfully.

The performance measurements only include the merge operation, not the time required to build or verify the trees. Invalid-input rejection was not separately tested.

## Conclusion

This exercise helped me understand how red-black trees can be combined without having to insert every element individually.

At first, inserting all the elements from one tree into the other might seem like the easiest solution. However, taking advantage of the black heights and the ordering of the keys makes it possible to merge the trees much more efficiently.

By reusing the existing nodes and only performing the necessary rotations and color changes, I was able to achieve an O(h) merge operation.

All 4,389 tests passed, including the test that merged two trees into a single tree containing 320,000 elements.
