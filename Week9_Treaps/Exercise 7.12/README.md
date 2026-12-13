# Exercise 7.12 – Treap Split Operation

## Problem Description

The purpose of this exercise is to modify a Treap to support a split(x) operation that removes all keys greater than x and returns a second Treap containing those keys.

The original Treap keeps all keys less than or equal to x.

The split operation should run in expected O(log n) time while allowing the size() method to continue running in O(1) time.

## Implementation

For this exercise, I built upon my modified Treap from Exercise 7.10, which already stores the size of each subtree and supports the get(i) operation.

I implemented a recursive splitNodes() method that separates the original Treap into two trees by rearranging existing node references.

If the current node's key is less than or equal to x, the node belongs in the original Treap, and the algorithm recursively splits its right subtree.

If the current node's key is greater than x, the node belongs in the second Treap, and the algorithm recursively splits its left subtree.

As the recursive calls return, the algorithm reconnects the appropriate nodes, updates their parent references, and recalculates their subtree sizes.

The existing priorities remain unchanged, which preserves the min-heap property.

## Example

Suppose the original Treap contains:

10, 20, 30, 40, 50, 60, 70

Calling:

```java
Treap<Integer> t2 = t.split(40);
```

Produces the following results:

| Original Treap | Returned Treap |
|---|---|
| 10 | 50 |
| 20 | 60 |
| 30 | 70 |
| 40 | |

The original Treap has a size of 4, and the returned Treap has a size of 3.

The key 40 remains in the original Treap because only keys greater than 40 are moved.

## Maintaining Subtree Sizes

The modifications from Exercise 7.10 are important because they allow the sizes of both resulting Treaps to be determined without counting every node.

After splitting, the size of each Treap is assigned using the stored subtree size of its root.

```java
n = subtreeSize(r);
second.n = subtreeSize(second.r);
```

Both assignments take O(1) time.

Without storing subtree sizes, counting the nodes after splitting could take O(n) time.

## Individual Testing

I tested the split operation using several different situations:

- Splitting at an existing key
- Splitting at a key that does not exist
- Splitting below the minimum key
- Splitting above the maximum key
- Splitting at the minimum key
- Splitting at the maximum key
- Splitting an empty Treap
- Splitting a Treap with one element
- Splitting a Treap containing negative keys
- Performing multiple consecutive splits
- Adding and removing keys from both resulting Treaps
- Verifying the independence of both Treaps
- Verifying the size and ranks of both Treaps

All 32 individual tests passed.

## Large Input Testing

I tested the implementation using randomly generated integers with a fixed seed of 42.

For each input size, I created a Treap and a TreeSet containing the same keys. I then split the Treap using 0 as the split value.

The original Treap retained all nonpositive keys, while the returned Treap contained all positive keys.

I compared every rank in both resulting Treaps against the corresponding values in the TreeSet to verify correctness.

I also removed every element from both Treaps after splitting to confirm that they continued to support removal operations.

## Experimental Results

All execution times are measured in milliseconds.

| N | Unique Keys | Original Size | Returned Size | Split Time (ms) |
|---:|---:|---:|---:|---:|
| 10,000 | 10,000 | 5,094 | 4,906 | 0.020645 |
| 20,000 | 20,000 | 10,041 | 9,959 | 0.033919 |
| 40,000 | 39,999 | 20,153 | 19,846 | 0.037016 |
| 80,000 | 79,998 | 40,189 | 39,809 | 0.033394 |
| 160,000 | 159,994 | 80,022 | 79,972 | 0.058195 |

Some randomly generated keys were duplicates, which explains why the number of unique keys was slightly smaller than N in some tests.

In every experiment, the combined sizes of the original and returned Treaps equaled the number of unique keys before splitting.

## Test Summary

| Test Category | Passed | Failed |
|---|---:|---:|
| Individual Tests | 32 | 0 |
| Large Input Tests | 5 | 0 |
| Total | 37 | 0 |

## Interpretation of Results

Based on my results, I noticed that the execution time of the split operation remained relatively small even as the number of elements increased significantly.

For 10,000 elements, the split operation took 0.020645 milliseconds. For 160,000 elements, it took 0.058195 milliseconds.

Although the input size increased by a factor of 16, the execution time only increased by approximately 2.82 times.

This supports the expected O(log n) running time because the algorithm does not need to visit every node in the Treap.

I also noticed that the execution times did not always increase consistently. For example, splitting 80,000 elements took slightly less time than splitting 40,000 elements.

This could be caused by randomly assigned priorities, differences in tree structure, JVM warm-up, or other processes running on the computer.

The timing measurements only include the split operation. Insertion, removal, and correctness verification are not included in the recorded split times.

## Time Complexity

| Operation | Expected Time | Worst-Case Time |
|---|---|---|
| split(x) | O(log n) | O(n) |
| get(i) | O(log n) | O(n) |
| add(x) | O(log n) | O(n) |
| remove(x) | O(log n) | O(n) |
| size() | O(1) | O(1) |
| Update a subtree size | O(1) | O(1) |

The split operation follows only one search path through the Treap.

At each visited node, the algorithm performs a constant amount of work to reconnect nodes and update subtree sizes.

Since the expected search path length in a randomized Treap is O(log n), the expected running time of split(x) is O(log n).

## Space Complexity

The overall storage complexity remains O(n) because the split operation transfers existing nodes rather than creating copies of them.

The recursive split operation requires expected O(log n) auxiliary space for recursive calls and temporary split results.

In the worst case, the auxiliary space complexity is O(n) if the Treap becomes completely unbalanced.

## Files

- ods/Treap.java - Modified Treap supporting subtree sizes, get(i), and split(x).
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

I successfully modified the Treap from Exercise 7.10 to support the split(x) operation.

The implementation separates the Treap into two independent trees while maintaining the binary search tree property, min-heap property, and accurate subtree sizes.

All 37 tests passed, including tests with up to 160,000 elements.

The experimental results support the expected O(log n) running time of the split operation while maintaining O(1) running time for size().

However, each input size was timed only once, so the experimental measurements support the theoretical complexity rather than mathematically proving it.