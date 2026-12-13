package Week13_Tries.Exercise 13.1;

public class README {
    
}

# Exercise 13.1 - Simplified BinaryTrie

## Problem

Design and implement a simplified version of the BinaryTrie that does not use jump pointers or a linked list.

The find(x) operation may be slower than the original implementation, but it must still have a time complexity of O(w), where w is the number of bits used to represent an integer.

## Solution

For this exercise, I implemented a simplified BinaryTrie that uses child pointers and parent pointers instead of jump pointers and a doubly linked list.

Each node contains:

- Two child pointers
- A parent pointer
- An integer value if the node is a leaf

The BinaryTrie uses 32 bits to represent Java integers.

Removing the jump pointers and linked list simplifies the structure because these additional pointers no longer need to be updated during insertion and removal.

However, the find(x) method must perform additional traversal to locate the successor of a value.

## Replacing Jump Pointers

In the original BinaryTrie, jump pointers help locate the smallest or largest leaf in a subtree when the required child does not exist.

In my implementation, I replace this functionality by traversing the tree directly.

If the required left child does not exist, I enter the right subtree and repeatedly follow the leftmost available child until I reach a leaf.

This returns the smallest value in that subtree.

Since the height of the trie is w, this traversal takes at most O(w) time.

## Replacing Linked List Pointers

The original BinaryTrie maintains a doubly linked list connecting its leaves in sorted order.

Without the linked list, I use parent pointers to locate the next larger value.

If the required right child does not exist, I move upward through the parent pointers until I find an ancestor where I arrived from its left child and a right subtree exists.

I then enter that right subtree and find its smallest value.

If no such ancestor exists, there is no successor, and the method returns null.

## Find Operation

The find(x) method returns the smallest stored integer greater than or equal to x.

The method works as follows:

1. Start at the root.
2. Follow the bits of x from the most significant bit to the least significant bit.
3. If an exact match is found, return the stored value.
4. If the required left child is missing, find the smallest value in the right subtree.
5. If the required right child is missing, backtrack using parent pointers.
6. Locate an available right subtree and return its smallest value.
7. Return null if no successor exists.

### Example

Suppose the BinaryTrie contains the values:

    2, 5, 7

The following searches produce:

| Operation | Result |
|-----------|--------|
| find(0) | 2 |
| find(2) | 2 |
| find(3) | 5 |
| find(4) | 5 |
| find(5) | 5 |
| find(6) | 7 |
| find(7) | 7 |
| find(8) | null |

## Add Operation

The add(x) method follows the bits of the integer from the root to a leaf.

If a required child does not exist, a new node is created.

Once the leaf is reached, the integer is stored.

If the integer already exists, the method returns false to prevent duplicate values.

Unlike the original BinaryTrie, this implementation does not need to update jump pointers or linked list pointers.

## Remove Operation

The remove(x) method follows the bits of x to locate its leaf.

If the value does not exist, the method returns false.

Otherwise, the value is removed, and the method follows parent pointers upward to remove unnecessary nodes.

Nodes are removed until a node with another child is reached or the root is reached.

## Supporting Negative Integers

Java integers are signed 32-bit values.

To maintain the correct numerical ordering of both positive and negative integers, I use the following expression when accessing the bits:

    x ^ Integer.MIN_VALUE

This flips the sign bit so that negative integers appear before nonnegative integers in the trie.

This allows find(x) to correctly handle the entire range of Java integers.

## Complexity Analysis

Let:

- n = number of stored integers
- w = number of bits used to represent an integer

### Find Complexity

The find(x) operation may require three traversals:

1. An initial downward traversal following the bits of x.
2. An upward traversal using parent pointers.
3. A downward traversal to locate the smallest value in a subtree.

Each traversal requires at most w steps.

Therefore:

    O(w) + O(w) + O(w)

    = O(3w)

    = O(w)

Although the simplified implementation may perform more traversal steps than the original BinaryTrie, its asymptotic time complexity remains O(w).

### Add Complexity

The add(x) method follows a path containing at most w edges.

Therefore, insertion requires O(w) time.

### Remove Complexity

The remove(x) method first follows a path of at most w edges to locate the value.

It may then move upward through at most w parent pointers to remove unnecessary nodes.

Therefore:

    O(w) + O(w) = O(w)

### Space Complexity

Each stored integer may require up to w additional nodes.

For n stored integers, the worst-case storage complexity is O(1 + nw), including the root node.

The simplified implementation eliminates the additional jump pointers and linked list pointers used by the original BinaryTrie.

## Complexity Comparison

| Operation | Original BinaryTrie | Simplified BinaryTrie |
|-----------|---------------------|-----------------------|
| add(x) | O(w) | O(w) |
| remove(x) | O(w) | O(w) |
| find(x) | O(w) | O(w) |
| size() | O(1) | O(1) |
| Storage | O(1 + nw) | O(1 + nw) |
| Jump pointers | Yes | No |
| Linked list | Yes | No |

## Testing

I created a Main.java file to test the correctness of the simplified BinaryTrie.

The tests included empty tries, insertion, duplicate values, exact searches, successor searches, removal, negative integers, and integer boundary values.

### Individual Tests

| Test | Expected | Actual | Result |
|------|----------|--------|--------|
| Empty Trie | null | null | Passed |
| Add 2 | true | true | Passed |
| Add 5 | true | true | Passed |
| Add 7 | true | true | Passed |
| Duplicate 5 | false | false | Passed |
| Find 2 | 2 | 2 | Passed |
| Find 5 | 5 | 5 | Passed |
| Find 7 | 7 | 7 | Passed |
| Find 0 | 2 | 2 | Passed |
| Find 3 | 5 | 5 | Passed |
| Find 4 | 5 | 5 | Passed |
| Find 6 | 7 | 7 | Passed |
| Find 8 | null | null | Passed |
| Remove 5 | true | true | Passed |
| Find 5 After Removal | 7 | 7 | Passed |
| Remove Missing 5 | false | false | Passed |
| Size | 2 | 2 | Passed |
| Add -10 | true | true | Passed |
| Add -3 | true | true | Passed |
| Find -8 | -3 | -3 | Passed |
| Find -1 | 2 | 2 | Passed |
| Add Minimum Integer | true | true | Passed |
| Add Maximum Integer | true | true | Passed |
| Find Minimum Integer | -2147483648 | -2147483648 | Passed |
| Find Maximum Integer | 2147483647 | 2147483647 | Passed |

### Large Input Tests

I also tested the implementation using randomly generated integers with input sizes ranging from 10,000 to 160,000.

I used Java's TreeSet as a reference to verify the results of insertion, searching, and removal.

The TreeSet ceiling(x) method was used to verify that find(x) returned the smallest integer greater than or equal to x.

A fixed random seed of 42 was used to make the tests reproducible.

### Actual Performance Results

All execution times are measured in milliseconds.

| Input Size | Add Time | Find Time | Remove Time | Final Size | Result |
|-----------:|---------:|----------:|------------:|-----------:|--------|
| 10,000 | 31.5120 | 20.1418 | 27.5029 | 0 | Passed |
| 20,000 | 35.5943 | 20.4006 | 21.9174 | 0 | Passed |
| 40,000 | 63.4979 | 42.4958 | 51.0885 | 0 | Passed |
| 80,000 | 122.7375 | 128.9796 | 131.2083 | 0 | Passed |
| 160,000 | 441.9496 | 205.5438 | 252.4899 | 0 | Passed |

### Final Terminal Output

```text
--------------------------------
Total tests passed: 30
All tests passed.
```

## Analysis of Results

All 30 tests passed successfully.

The simplified BinaryTrie correctly handled both positive and negative integers, prevented duplicate insertions, and returned the correct successor when a requested value was not present.

The large input tests also verified that all inserted values could be removed successfully. The final size was zero after every large test.

As the input size increased, the total execution times generally increased because more operations were performed.

However, the execution times did not increase at a perfectly consistent rate. Factors such as memory allocation, garbage collection, and JVM optimization may affect the measurements.

The timings also include the TreeSet operations used to verify correctness. Therefore, these measurements are not isolated benchmarks of the BinaryTrie itself.

The theoretical analysis establishes that each add, remove, and find operation requires O(w) time.

## Folder Structure

```text
Week13_Tries/
└── Exercise 13.1/
    ├── SimplifiedBinaryTrie.java
    ├── Main.java
    └── README.md
```

## How to Compile and Run

From the Exercise 13.1 directory:

```powershell
javac SimplifiedBinaryTrie.java Main.java
java -cp . Main
```

## Implementation Notes

I created a standalone integer-based BinaryTrie rather than directly modifying the original generic textbook class.

The implementation does not contain jump pointers or a doubly linked list.

Parent and child pointers are used to replace their functionality.

The implementation supports signed 32-bit Java integers.

## Conclusion

For this exercise, I successfully implemented a simplified BinaryTrie without using jump pointers or linked list pointers.

By using parent pointers to backtrack and child pointers to locate the smallest value in a subtree, I was able to maintain the required O(w) time complexity for find(x).

The add(x) and remove(x) operations also maintain O(w) time complexity.

All 30 tests passed, including large tests containing up to 160,000 randomly generated integers.

The results demonstrate that jump pointers and linked list pointers are not necessary to maintain the BinaryTrie's asymptotic time complexity.
