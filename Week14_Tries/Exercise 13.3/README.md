
# Exercise 13.3 - Variable-Length String Trie

## Problem

We can think of a BinaryTrie as a structure that stores bit strings of length w in such a way that each bitstring is represented as a root-to-leaf path.

Extend this idea into an SSet implementation that stores variable-length strings and implements add(s), remove(s), and find(s) in time proportional to the length of s.

Hint: Each node in the data structure should store a hash table that is indexed by character values.

## Solution

For this exercise, I implemented a StringTrie that extends the idea of a BinaryTrie to support variable-length strings.

Instead of using two child pointers to represent binary digits, each node contains a HashMap that maps characters to child nodes.

Each node contains:

- A HashMap<Character, Node> for its children
- A parent pointer
- A character representing its incoming edge
- A boolean indicating the end of a stored string
- The stored string if the node represents the end of a word
- A cached minimum string for its subtree

Unlike a BinaryTrie, a stored string does not necessarily end at a leaf because one string can be a prefix of another string.

For example, both "car" and "care" can exist in the trie at the same time.

## Example Trie

Suppose the following strings are inserted:

    car, care, cat, dog

The resulting trie looks like this:

```text
          root
         /    \
        c      d
        |      |
        a      o
       / \     |
      r*  t*   g*
      |
      e*
```

The asterisk indicates that a node represents the end of a stored string.

The node representing "car" is marked as the end of a string even though it has a child representing the final character of "care".

## Add Operation

The add(s) method starts at the root and processes each character in the string.

For each character:

1. Check whether the character exists in the current node's HashMap.
2. Create a new child node if the character does not exist.
3. Move to the corresponding child node.
4. Repeat until all characters have been processed.

Once the final node is reached, it is marked as the end of a stored string.

If the node is already marked as the end of a string, the method returns false because duplicate values are not allowed.

After insertion, the cached minimum strings are updated along the path back to the root.

## Remove Operation

The remove(s) method follows the characters of the requested string through the trie.

If a required character does not exist or the final node does not represent a stored string, the method returns false.

Otherwise, the method removes the stored string and clears its end-of-word marker.

Unnecessary nodes are removed by following parent pointers toward the root.

A node is only deleted if:

- It does not represent the end of another stored string.
- It does not have any children.

The cached minimum strings are then updated.

This ensures that removing a string does not accidentally remove another string that shares the same prefix.

For example, removing "car" does not remove "care".

## Find Operation

The find(s) method returns the smallest stored string that is lexicographically greater than or equal to s.

This follows the behavior of an SSet rather than simply checking whether a string exists.

The method follows the characters of the requested string while keeping track of the closest lexicographically greater alternative.

At each node, the method checks for a child whose character is greater than the current character being searched.

If such a child exists, its cached minimum string becomes a possible successor.

The method continues following the requested string whenever possible.

If the required character does not exist, the best available successor is returned.

If no successor exists, the method returns null.

### Example

Suppose the trie contains:

    app
    apple
    banana
    car
    care
    cat
    dog

The following searches produce:

| Operation | Result |
|-----------|--------|
| find("app") | app |
| find("a") | app |
| find("appl") | apple |
| find("b") | banana |
| find("cab") | car |
| find("card") | care |
| find("cas") | cat |
| find("cow") | dog |
| find("zebra") | null |

## Cached Minimum Strings

Each node stores a reference to the smallest string contained in its subtree.

If a node represents the end of a stored string, that string is the minimum because a prefix comes before its extensions in lexicographical order.

Otherwise, the minimum is obtained from the child with the smallest character.

Caching these values is important because the successor of a short search string could be a much longer string.

Without cached minimum values, finding the successor might require traversing the entire length of that longer string.

By storing a reference to the minimum string, the find(s) method can return the successor without performing this additional traversal.

The cached values are updated after insertion and removal.

## Complexity Analysis

Let:

- m = length of the input string
- n = number of stored strings
- A = size of the character alphabet
- L = total length of all stored strings

### Add Complexity

The add(s) method processes each character in the input string once while moving downward through the trie.

After insertion, it moves upward through at most m parent pointers to update the cached minimum values.

Updating a node's minimum may require examining up to A children.

Therefore, accounting for the alphabet size, the expected amortized time complexity is:

    O(A(m + 1))

Since the character alphabet is fixed, A is treated as a constant.

Therefore:

    O(A(m + 1)) = O(m + 1)

For nonempty strings, this simplifies to O(m).

### Remove Complexity

The remove(s) method follows at most m character edges to locate the requested string.

It may then remove unnecessary nodes and update cached minimum values while moving back toward the root.

Each node contains at most A distinct character children.

Therefore, the expected amortized time complexity is:

    O(A(m + 1))

For a fixed alphabet and nonempty strings:

    O(m)

### Find Complexity

The find(s) method examines at most m characters.

At each node, it checks the child HashMap for the smallest character greater than the current search character.

Since each node contains at most A distinct children, the expected time complexity is:

    O(A(m + 1))

For a fixed alphabet and nonempty strings:

    O(m)

The cached minimum strings prevent the operation from depending on the length of the returned successor.

### Space Complexity

Each character in a stored string may require an additional node.

However, strings with common prefixes share nodes, reducing the amount of storage required.

If L represents the total length of all stored strings, the worst-case storage complexity for a fixed alphabet is:

    O(1 + L)

The cached minimum values store references to existing strings rather than creating new copies.

The operations are implemented iteratively and use O(1) auxiliary working space, excluding newly allocated trie nodes and hash table storage.

## Complexity Summary

| Operation | Expected Complexity for Fixed Alphabet |
|-----------|----------------------------------------|
| add(s) | O(m + 1) amortized |
| remove(s) | O(m + 1) amortized |
| find(s) | O(m + 1) |
| size() | O(1) |
| Storage | O(1 + L) |
| Auxiliary Working Space | O(1) |

For nonempty strings, O(m + 1) simplifies to O(m), satisfying the required time complexity under the fixed-alphabet assumption.

## Testing

I created a Main.java file to test the correctness and performance of the StringTrie.

The tests included:

- Empty tries
- String insertion
- Duplicate strings
- Exact searches
- Lexicographical successor searches
- Strings with shared prefixes
- String removal
- Removal of nonexistent strings
- Empty strings
- Case-sensitive ordering
- Large randomly generated inputs

### Individual Tests

| Test | Expected | Actual | Result |
|------|----------|--------|--------|
| Empty Trie | null | null | Passed |
| Add apple | true | true | Passed |
| Add app | true | true | Passed |
| Add banana | true | true | Passed |
| Add car | true | true | Passed |
| Add care | true | true | Passed |
| Add cat | true | true | Passed |
| Add dog | true | true | Passed |
| Duplicate apple | false | false | Passed |
| Find apple | apple | apple | Passed |
| Find app | app | app | Passed |
| Find banana | banana | banana | Passed |
| Find car | car | car | Passed |
| Find care | care | care | Passed |
| Find cat | cat | cat | Passed |
| Find dog | dog | dog | Passed |
| Find a | app | app | Passed |
| Find appl | apple | apple | Passed |
| Find b | banana | banana | Passed |
| Find cab | car | car | Passed |
| Find card | care | care | Passed |
| Find cas | cat | cat | Passed |
| Find cow | dog | dog | Passed |
| Find zebra | null | null | Passed |
| Remove car | true | true | Passed |
| Find car After Removal | care | care | Passed |
| Find care After Removal | care | care | Passed |
| Remove Missing car | false | false | Passed |
| Remove app | true | true | Passed |
| Find app After Removal | apple | apple | Passed |
| Size | 5 | 5 | Passed |
| Add Empty String | true | true | Passed |
| Find Empty String | "" | "" | Passed |
| Remove Empty String | true | true | Passed |
| Find Empty String After Removal | apple | apple | Passed |
| Add Apple | true | true | Passed |
| Find Apple | Apple | Apple | Passed |
| Find Lowercase apple | apple | apple | Passed |

### Large Input Tests

I also tested the StringTrie using randomly generated strings with input sizes ranging from 10,000 to 160,000.

Each randomly generated string contained between 1 and 12 lowercase letters.

A fixed random seed of 42 was used to make the tests reproducible.

I used Java's TreeSet as a reference to verify that the StringTrie correctly performed insertion, searching, and removal.

The TreeSet ceiling(s) method was used to verify the results of find(s).

### Actual Performance Results

All execution times are measured in milliseconds.

| Input Size | Unique Strings | Add Time | Find Time | Remove Time | Final Size | Result |
|-----------:|---------------:|---------:|----------:|------------:|-----------:|--------|
| 10,000 | 8,792 | 56.1737 | 53.9220 | 24.4212 | 0 | Passed |
| 20,000 | 17,208 | 67.6665 | 50.6222 | 52.1473 | 0 | Passed |
| 40,000 | 33,740 | 103.9132 | 112.5293 | 117.9046 | 0 | Passed |
| 80,000 | 66,330 | 172.4403 | 206.4540 | 193.0742 | 0 | Passed |
| 160,000 | 130,007 | 388.4916 | 312.8288 | 320.9955 | 0 | Passed |

### Final Terminal Output

```text
--------------------------------
Total tests passed: 43
All tests passed.
```

## Analysis of Results

All 43 tests passed successfully, including 38 individual tests and 5 large input tests.

The StringTrie correctly handled variable-length strings, shared prefixes, duplicate values, empty strings, and case-sensitive ordering.

The find(s) method successfully returned the smallest stored string greater than or equal to the requested string.

The removal tests also demonstrated that deleting a string does not affect other stored strings that share the same prefix.

For example, removing "car" did not remove "care".

The number of unique strings was smaller than the total number of randomly generated strings because some generated strings were duplicates.

This demonstrates that the StringTrie correctly prevents duplicate insertions.

The final size was zero after every large input test, confirming that all stored strings were successfully removed.

As the input size increased, the total execution times generally increased because more operations were performed.

The implementation successfully processed 160,000 randomly generated strings, including 130,007 unique strings.

The execution times did not increase at a perfectly consistent rate. Factors such as garbage collection, memory allocation, hash table resizing, and JVM optimization may affect the measurements.

## Testing Limitations

The performance measurements include the TreeSet operations used to verify correctness. Therefore, the reported times are not isolated measurements of the StringTrie itself.

The large input tests increase the number of strings while keeping string lengths between 1 and 12 characters.

Consequently, these tests demonstrate correctness and performance as the number of strings increases, but they do not independently establish how execution time scales with string length.

The theoretical complexity analysis establishes the expected O(m) time complexity for nonempty strings under the fixed-alphabet assumption.

The implementation scans child hash tables when determining lexicographical ordering. Therefore, if the alphabet size is not treated as a constant, the complexity depends on both the string length and alphabet size.

## Folder Structure

```text
Week14_Tries/
└── Exercise 13.3/
    ├── StringTrie.java
    ├── Main.java
    └── README.md
```

## How to Compile and Run

From the Data-Structures repository:

```powershell
cd "Week14_Tries/Exercise 13.3"

javac StringTrie.java Main.java

java -cp . Main
```

## Implementation Notes

I created a standalone StringTrie that follows the behavior of an SSet rather than directly implementing the textbook's generic SSet interface.

Each node uses a HashMap indexed by Java character values, following the hint provided in the exercise.

The implementation uses Java's natural case-sensitive string ordering.

Cached minimum strings are used to avoid traversing potentially longer successor strings.

The complexity analysis assumes a fixed character alphabet and accounts for the expected and amortized behavior of hash table operations.

## Conclusion

For this exercise, I successfully extended the idea of a BinaryTrie into a StringTrie that supports variable-length strings.

By replacing binary child pointers with character-indexed hash tables, the trie can store strings of different lengths while sharing common prefixes.

The use of cached minimum strings allows the find(s) operation to return the correct lexicographical successor without traversing the entire successor string.

Under the fixed-alphabet assumption, the add(s), remove(s), and find(s) operations maintain the required expected O(m) time complexity for nonempty strings, with amortized bounds for updates.

All 43 tests passed successfully, including large tests containing up to 160,000 randomly generated strings.
