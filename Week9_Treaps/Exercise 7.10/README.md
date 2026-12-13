# Exercise 7.10 – Treap with Rank-Based Search

## Problem Description

The purpose of this exercise is to modify a Treap to include a get(i) operation that returns the key with rank i.

The rank of a key is its position when all the keys are placed in sorted order, starting at 0 for the smallest key.

## Implementation

I modified the original Treap implementation by adding a subtreeSize variable to each node. This variable stores the total number of nodes in the subtree rooted at that node, including the node itself.

The subtree size is calculated using:

subtreeSize = 1 + leftSubtreeSize + rightSubtreeSize

Whenever a node is inserted or removed, the affected subtree sizes are updated. I also modified the left and right rotation methods to update the subtree sizes of the nodes involved in each rotation.

This allows the Treap to maintain accurate subtree sizes without having to traverse the entire tree after every operation.

## How get(i) Works

The get(i) method starts at the root and checks the size of the current node's left subtree.

- If i is smaller than the left subtree size, move to the left child.
- If i equals the left subtree size, return the current node's key.
- If i is greater than the left subtree size, subtract the left subtree size plus 1 from i and move to the right child.

This process continues until the correct key is found.

If the requested rank is negative or greater than or equal to the number of elements, the method throws an IndexOutOfBoundsException.

## Example

Suppose the Treap contains the following keys:

10, 20, 30, 40, 50, 60, 70

| Operation | Returned Key |
|---|---:|
| get(0) | 10 |
| get(1) | 20 |
| get(2) | 30 |
| get(3) | 40 |
| get(4) | 50 |
| get(5) | 60 |
| get(6) | 70 |

After removing 40, the sorted keys become:

10, 20, 30, 50, 60, 70

Calling get(3) now returns 50 because the ranks have changed.

## Individual Testing

I tested the modified Treap using several different situations, including:

- Empty Treap
- Inserting multiple keys
- Retrieving every key by rank
- Negative ranks
- Ranks outside the valid range
- Duplicate insertions
- Removing keys
- Removing the smallest key
- Removing the largest key
- Removing a key that does not exist
- Negative keys
- Removing all elements
- Checking ranks after insertions and removals

All 26 individual tests passed.

## Large Input Testing

I also tested the implementation with larger input sizes to make sure that the get(i) operation continued to work correctly as the number of elements increased.

I used randomly generated integers with a fixed seed of 42 and compared the results against Java's TreeSet.

The TreeSet provided a reference for checking whether insertions, removals, and rank-based searches returned the correct results.

## Experimental Results

All times are measured in milliseconds.

| N | Unique Keys | Add (ms) | Get (ms) | Remove (ms) |
|---:|---:|---:|---:|---:|
| 10,000 | 10,000 | 160.2074 | 63.2119 | 115.4022 |
| 20,000 | 20,000 | 86.2852 | 6.1972 | 40.1595 |
| 40,000 | 39,999 | 94.5914 | 9.6199 | 114.3573 |
| 80,000 | 79,998 | 170.8604 | 17.3714 | 194.6891 |
| 160,000 | 159,994 | 711.7463 | 39.8429 | 467.7260 |

Some of the randomly generated keys were duplicates, which explains why the number of unique keys was slightly smaller than N in some tests.

## Test Summary

| Test Category | Passed | Failed |
|---|---:|---:|
| Individual Tests | 26 | 0 |
| Large Input Tests | 5 | 0 |
| Total | 31 | 0 |

## Interpretation of Results

Based on my results, the modified Treap successfully returned the correct key for every rank that was tested.

Even when the input size increased to 160,000 elements, the get(i) operation continued to return the correct results.

The tests also showed that the subtree sizes were maintained correctly during the tested insertions, removals, and rotations.

I noticed that the execution times did not always increase consistently. For example, the test with 10,000 elements took longer for rank searches than the test with 20,000 elements. This could be caused by JVM warm-up, memory management, or other processes running on the computer.

The recorded times also include correctness checks and, for insertion and removal, TreeSet operations. Therefore, they are not measurements of the Treap alone.

## Time Complexity

| Operation | Expected Time | Worst-Case Time |
|---|---|---|
| get(i) | O(log n) | O(n) |
| add(x) | O(log n) | O(n) |
| remove(x) | O(log n) | O(n) |
| rotateLeft() | O(1) | O(1) |
| rotateRight() | O(1) | O(1) |
| Update a single subtree size | O(1) | O(1) |

The get(i) operation only follows one path through the tree. Since a randomized Treap has an expected height of O(log n), the expected running time of get(i) is O(log n).

Maintaining subtree sizes does not increase the asymptotic time complexity of insertion or removal.

## Space Complexity

Each node stores one additional integer representing its subtree size.

Since there are n nodes, the additional storage required is O(n). The overall space complexity of the Treap remains O(n).

The get(i) operation uses an iterative approach, so its auxiliary space complexity is O(1).

## Files

- ods/Treap.java - Modified Treap with subtree sizes and rank-based searching.
- ods/BinarySearchTree.java - Original textbook implementation.
- ods/BinaryTree.java - Original textbook implementation.
- ods/DefaultComparator.java - Original textbook comparator.
- ods/SSet.java - Original textbook interface.
- Main.java - Runs individual and large input tests.
- README.md - Explains the implementation and experimental results.

## How to Compile and Run

Compile:

```bash
javac ods/*.java Main.java
```

Run:

```bash
java -cp . Main
```

## Conclusion

I successfully modified the original Treap to support rank-based searching through the get(i) operation.

By storing the size of each subtree, the Treap can locate a key based on its sorted position without traversing the entire tree.

All 31 tests passed, including tests with up to 160,000 elements. The modified Treap maintains its original expected O(log n) insertion and removal times while also supporting get(i) in expected O(log n) time.

Although the experimental results support the correctness of the implementation, the timing measurements alone do not prove the theoretical time complexity.