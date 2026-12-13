
# Exercise 13.4 - Distance-Sensitive XFastTrie

## Problem

For an integer x in the range 0 to 2^w - 1, let d(x) denote the difference between x and the value returned by find(x).

If find(x) returns null, then d(x) is defined as 2^w.

For example, if find(23) returns 43:

    d(23) = 43 - 23 = 20

The exercise requires two modified versions of the XFastTrie find(x) operation.

1. Design and implement a modified find(x) operation that runs in O(1 + log d(x)) expected time.

2. Design and implement a modified find(x) operation that runs in O(1 + log log d(x)) expected time.

The hint suggests starting with the hash table t[w], which contains all stored integer values and allows exact matches to be found in constant expected time.

## Solution

For this exercise, I implemented a ModifiedXFastTrie containing three different search methods:

- find(x): O(log w) expected time
- findLog(x): O(1 + log d(x)) expected time
- findLogLog(x): O(1 + log log d(x)) expected time

The implementation uses hash tables at each prefix depth to locate stored integer prefixes efficiently.

Each prefix entry stores:

- The minimum integer contained in its subtree.
- The maximum integer contained in its subtree.

These cached values allow the search methods to determine whether a prefix block contains a valid successor without traversing the entire subtree.

The implementation uses Java long values to support unsigned 32-bit integers.

The supported integer range is:

    0 to 4,294,967,295

Therefore:

    w = 32
    2^w = 4,294,967,296

## Understanding Distance

Suppose the XFastTrie contains the following integers:

    10, 20, 43, 60, 85

The following table demonstrates the distance between a search value and its successor.

| Search Value | Successor | Distance |
|-------------:|----------:|---------:|
| 10 | 10 | 0 |
| 20 | 20 | 0 |
| 42 | 43 | 1 |
| 40 | 43 | 3 |
| 23 | 43 | 20 |
| 61 | 85 | 24 |
| 90 | null | 4,294,967,296 |

The goal of the modified search algorithms is to perform fewer operations when the successor is close to the requested integer.

## Prefix Blocks

The XFastTrie stores integer prefixes in hash tables at different depths.

A prefix block containing k ignored low-order bits represents a range of 2^k possible integers.

For example:

| Ignored Bits (k) | Block Size |
|-----------------:|-----------:|
| 0 | 1 |
| 1 | 2 |
| 2 | 4 |
| 3 | 8 |
| 4 | 16 |
| 5 | 32 |
| 8 | 256 |
| 16 | 65,536 |
| 32 | 4,294,967,296 |

The modified search algorithms examine the prefix block containing x and the immediately following prefix block.

This is necessary because two integers that are numerically close may have very different binary prefixes.

For example:

    127 = 01111111
    128 = 10000000

Although these integers differ by only one, they do not share a common leading bit in their 8-bit representations.

Checking adjacent prefix blocks allows the algorithm to find nearby successors without unnecessarily searching higher levels of the trie.

## Determining Whether a Successor Exists

I implemented a helper method called hasSuccessor(x, k).

This method checks whether a valid successor exists in either:

1. The prefix block containing x.
2. The immediately following prefix block.

The current block contains a valid successor if its cached maximum is greater than or equal to x.

If the current block does not contain a successor, the method checks whether the next block exists.

Every value in the next block is greater than x.

The success condition is monotonic. Once a successful level is found, all larger block levels will also contain a valid successor.

This property allows binary search to be used.

## Retrieving the Correct Successor

The getSuccessor(x, k) method retrieves the successor from the smallest successful block level.

If the current block contains a valid successor, the method returns its cached maximum.

This is correct because the search has identified the smallest successful level.

For k greater than zero, the previous unsuccessful level establishes that no successor exists in the smaller block containing x or its immediately following block.

Consequently, any valid successor in the current block must be in the portion already ruled out by the previous level. Thus, for the specific two-block search used here, a first successful level greater than zero must obtain its successor from the next block.

At level zero, the current block contains only x itself, so its minimum and maximum are both x.

If the current block does not contain a successor, the cached minimum of the next block is returned.

If neither block contains a successor, the method returns null.

## Part 1 - O(1 + log d(x)) Expected Time

The first modified search method is called findLog(x).

The algorithm begins by checking the hash table at depth w for an exact match.

If x exists, it is returned immediately in constant expected time.

Otherwise, the algorithm examines progressively larger prefix blocks.

The number of ignored bits increases by one during each iteration.

### Algorithm

1. Check t[w] for an exact match.
2. Start with k = 0.
3. Check the current and next prefix blocks.
4. If a successor exists, return the correct successor.
5. Otherwise, increase k by one.
6. Repeat until a successor is found or all levels have been examined.
7. Return null if no successor exists.

### Example

Suppose the trie contains:

    10, 20, 43, 60, 85

Search for:

    x = 23

The correct successor is 43.

Therefore:

    d(23) = 43 - 23 = 20

The algorithm examines the following blocks:

| k | Block Size | Current Block | Next Block | Successor Found |
|--:|-----------:|---------------|------------|-----------------|
| 0 | 1 | 23 | 24 | No |
| 1 | 2 | 22-23 | 24-25 | No |
| 2 | 4 | 20-23 | 24-27 | No |
| 3 | 8 | 16-23 | 24-31 | No |
| 4 | 16 | 16-31 | 32-47 | Yes |

The smallest stored integer in the next block is 43.

Therefore:

    findLog(23) = 43

### Complexity Analysis

Let d represent the distance between x and its successor.

A block size of at least d guarantees that the successor is located in either the current block or the next block.

Therefore:

    2^k >= d

Taking the base-2 logarithm:

    k >= log2(d)

The algorithm requires at most O(1 + log d) iterations.

Each iteration performs a constant number of expected O(1) hash table lookups.

Therefore, the total expected time complexity is:

    O(1 + log d(x))

Exact matches and distance-one searches require constant expected time.

## Part 2 - O(1 + log log d(x)) Expected Time

The second modified search method is called findLogLog(x).

Instead of increasing the number of ignored bits by one during each iteration, this algorithm uses exponential search.

The number of ignored bits doubles until a successful level is found.

After finding a successful level, binary search determines the smallest successful level.

### Algorithm

1. Check t[w] for an exact match.
2. Check level k = 0 for an immediately adjacent successor.
3. Start exponential search with k = 1.
4. Double k until a successful level is found or k reaches w.
5. Use binary search between the last unsuccessful level and the first successful level.
6. Locate the smallest successful level.
7. Return the correct successor.
8. Return null if no successor exists.

### Exponential Search Levels

| Iteration | Ignored Bits (k) | Block Size |
|----------:|-----------------:|-----------:|
| 1 | 1 | 2 |
| 2 | 2 | 4 |
| 3 | 4 | 16 |
| 4 | 8 | 256 |
| 5 | 16 | 65,536 |
| 6 | 32 | 4,294,967,296 |

This allows the algorithm to skip unnecessary levels when the successor is farther away.

### Example

Suppose:

    x = 23
    Successor = 43
    d(x) = 20

The exponential search examines:

    k = 1
    k = 2
    k = 4

At k = 4, the algorithm finds a successful block.

Binary search then checks the levels between the last unsuccessful level and the first successful level.

The smallest successful level is k = 4.

Therefore:

    findLogLog(23) = 43

### Complexity Analysis

A successful block is guaranteed once:

    k >= log2(d)

During exponential search, k doubles after each unsuccessful iteration.

After j doublings:

    k = 2^j

Therefore, a sufficient level is reached when:

    2^j >= log2(d)

Taking the base-2 logarithm:

    j >= log2(log2(d))

The exponential search requires:

    O(1 + log log d)

The binary search examines an interval containing at most O(1 + log d) levels.

Therefore, the binary search also requires:

    O(1 + log log d)

Combining both stages:

    O(1 + log log d) + O(1 + log log d)

    = O(1 + log log d)

Therefore, the total expected time complexity is:

    O(1 + log log d(x))

## Special Cases

### Exact Match

If x exists in the trie, both modified algorithms return x directly from the hash table at depth w.

In this case:

    d(x) = 0

The search requires O(1) expected time.

### Distance of One

If the successor is x + 1, it can be found by checking the adjacent block at level zero.

Both modified algorithms require O(1) expected time.

The logarithmic bounds are interpreted with constant-time handling for distances of zero and one.

### No Successor

If no stored integer is greater than or equal to x:

    d(x) = 2^w

For findLog(x):

    O(1 + log(2^w))
    = O(w)

For findLogLog(x):

    O(1 + log log(2^w))
    = O(1 + log w)

Therefore, both methods satisfy their required complexity bounds when no successor exists.

## Add Operation

The add(x) method inserts the integer into the hash tables at every prefix depth.

If a prefix does not exist, a new entry is created.

If a prefix already exists, its cached minimum and maximum values are updated when necessary.

Duplicate integers are rejected.

Since there are w + 1 prefix levels, insertion requires O(w) expected amortized time.

## Remove Operation

The remove(x) method removes the integer from the hash table at depth w.

It then moves upward through the prefix levels.

If a prefix no longer contains any stored integers, its entry is removed.

Otherwise, its minimum and maximum values are recalculated using its remaining child prefixes.

Since at most w + 1 levels are examined, removal requires O(w) expected time.

## Space Complexity

Each stored integer may contribute a prefix entry at each of the w + 1 levels.

However, integers with common prefixes share entries.

For n stored integers, the worst-case storage complexity is:

    O(w + nw)

The additional O(w) term accounts for the collection of hash tables.

The search algorithms use O(1) auxiliary working space.

## Complexity Comparison

| Operation | Expected Time Complexity |
|-----------|--------------------------|
| find(x) | O(log w) |
| findLog(x) | O(1 + log d(x)) |
| findLogLog(x) | O(1 + log log d(x)) |
| add(x) | O(w) amortized |
| remove(x) | O(w) |
| size() | O(1) |
| Storage | O(w + nw) |
| Search Auxiliary Space | O(1) |

The expected time bounds assume constant expected time for individual hash table lookups.

## Testing

I created a Main.java file to verify the correctness of all three search methods.

The tests included:

- Empty tries
- Integer insertion
- Duplicate integers
- Exact matches
- Different successor distances
- Searches below the minimum value
- Searches above the maximum value
- Integer removal
- Removal of nonexistent integers
- Binary boundary cases
- Unsigned integer boundary values
- Large randomly generated inputs

### Individual Search Tests

| Test | Search Value | Expected | Original Find | Log Find | LogLog Find | Distance | Result |
|------|-------------:|---------:|--------------:|---------:|------------:|---------:|--------|
| Empty Trie | 10 | null | null | null | null | 4294967296 | Passed |
| Exact Match 10 | 10 | 10 | 10 | 10 | 10 | 0 | Passed |
| Exact Match 43 | 43 | 43 | 43 | 43 | 43 | 0 | Passed |
| Distance 1 | 42 | 43 | 43 | 43 | 43 | 1 | Passed |
| Distance 3 | 40 | 43 | 43 | 43 | 43 | 3 | Passed |
| Distance 20 | 23 | 43 | 43 | 43 | 43 | 20 | Passed |
| Distance 24 | 61 | 85 | 85 | 85 | 85 | 24 | Passed |
| Below Minimum | 0 | 10 | 10 | 10 | 10 | 10 | Passed |
| Above Maximum | 90 | null | null | null | null | 4294967296 | Passed |
| Find 43 After Removal | 43 | 60 | 60 | 60 | 60 | 17 | Passed |
| Boundary 127 to 128 | 127 | 128 | 128 | 128 | 128 | 1 | Passed |
| Boundary 255 to 256 | 255 | 256 | 256 | 256 | 256 | 1 | Passed |
| Boundary 65535 to 65536 | 65535 | 65536 | 65536 | 65536 | 65536 | 1 | Passed |
| Find Minimum | 0 | 0 | 0 | 0 | 0 | 0 | Passed |
| Find Maximum | 4294967295 | 4294967295 | 4294967295 | 4294967295 | 4294967295 | 0 | Passed |
| Near Maximum | 4294967294 | 4294967295 | 4294967295 | 4294967295 | 4294967295 | 1 | Passed |

### Insertion and Removal Tests

| Test | Expected | Actual | Result |
|------|----------|--------|--------|
| Add 10 | true | true | Passed |
| Add 20 | true | true | Passed |
| Add 43 | true | true | Passed |
| Add 60 | true | true | Passed |
| Add 85 | true | true | Passed |
| Duplicate 43 | false | false | Passed |
| Remove 43 | true | true | Passed |
| Remove Missing 43 | false | false | Passed |
| Size | 4 | 4 | Passed |
| Add 128 | true | true | Passed |
| Add 256 | true | true | Passed |
| Add 65536 | true | true | Passed |
| Add Minimum | true | true | Passed |
| Add Maximum | true | true | Passed |

## Large Input Tests

I tested the implementation using randomly generated unsigned integers with the following input sizes:

    10,000
    20,000
    40,000
    80,000
    160,000

A fixed random seed of 42 was used to make the tests reproducible.

Java's TreeSet was used as a reference to verify insertion, searching, and removal.

The TreeSet ceiling(x) method was used to determine the correct successor for each search.

Each large test contained three types of search queries:

1. Exact matches with stored integers.
2. Searches for integers immediately below stored integers.
3. Random searches throughout the unsigned integer range.

All three search methods processed the same queries.

The expected results were calculated before the timed search loops to avoid including TreeSet search operations in the performance measurements.

## Actual Performance Results

All execution times are measured in milliseconds.

| Input Size | Unique Values | Original Find | Log Find | LogLog Find | Final Size | Result |
|-----------:|--------------:|--------------:|---------:|------------:|-----------:|--------|
| 10,000 | 10,000 | 11.2264 | 9.2819 | 6.2346 | 0 | Passed |
| 20,000 | 20,000 | 47.5746 | 18.3129 | 10.9963 | 0 | Passed |
| 40,000 | 39,999 | 31.2490 | 52.4601 | 32.2117 | 0 | Passed |
| 80,000 | 79,998 | 43.7803 | 48.9465 | 35.7541 | 0 | Passed |
| 160,000 | 159,994 | 203.7480 | 125.6008 | 102.2494 | 0 | Passed |

## Performance Comparison

| Input Size | Fastest Search Method |
|-----------:|-----------------------|
| 10,000 | findLogLog(x) |
| 20,000 | findLogLog(x) |
| 40,000 | find(x) |
| 80,000 | findLogLog(x) |
| 160,000 | findLogLog(x) |

The findLogLog(x) method was the fastest in four out of the five large input tests.

The original-style find(x) method was the fastest for the input size of 40,000.

### Largest Input Comparison

For 160,000 input values, the execution times were:

    Original Find: 203.7480 ms
    Log Find:      125.6008 ms
    LogLog Find:   102.2494 ms

The percentage reduction in execution time for findLog(x) compared to find(x) was:

    (203.7480 - 125.6008) / 203.7480 * 100

    = 38.36%

The percentage reduction in execution time for findLogLog(x) compared to find(x) was:

    (203.7480 - 102.2494) / 203.7480 * 100

    = 49.82%

For the largest input, findLogLog(x) completed the search workload in approximately half the time required by the original-style find(x) method.

## Final Terminal Output

```text
--------------------------------
Total tests passed: 35
All tests passed.
```

## Analysis of Results

All 35 tests passed successfully, including 30 individual tests and 5 large input tests.

All three search methods returned the same correct successors.

The binary boundary tests demonstrated that the modified algorithms correctly handle integers that are numerically close but have different binary prefixes.

For example, searching for 127 correctly returned 128.

The implementation also successfully handled the minimum and maximum unsigned 32-bit integer values.

The large input tests demonstrated that the modified search methods can process large collections of randomly generated integers.

The final size was zero after every large test, confirming that all inserted integers were successfully removed.

The findLogLog(x) method generally performed better than the other two search methods for the tested workload.

This is consistent with the theoretical advantages of distance-sensitive searching, particularly because approximately two-thirds of the search queries were exact matches or searches immediately below stored values.

However, the modified methods were not always faster than the original-style search.

For example, the original-style find(x) method was slightly faster than findLogLog(x) for 40,000 input values.

This demonstrates that actual execution times depend on more than asymptotic complexity alone.

## Testing Limitations

The performance measurements represent a single timed run for each input size.

Factors such as JVM optimization, garbage collection, memory allocation, caching, and the order in which the methods were tested may affect the measurements.

The search workload intentionally contains many exact matches and nearby successors.

Therefore, the results should not be interpreted as showing that the modified search methods are always faster for every possible workload.

Although TreeSet reference searches were performed before the timed loops, the measurements still include correctness comparisons.

The tests vary the number of stored integers rather than independently varying successor distance.

Therefore, the theoretical complexity analysis, rather than the timing results alone, establishes the required distance-sensitive complexity bounds.

## Folder Structure

```text
Week14_Tries/
└── Exercise 13.4/
    ├── ModifiedXFastTrie.java
    ├── Main.java
    └── README.md
```

## How to Compile and Run

From the Data-Structures repository:

```powershell
cd "Week14_Tries/Exercise 13.4"

javac ModifiedXFastTrie.java Main.java

java -Xmx2g -cp . Main
```

The -Xmx2g option allows Java to use up to 2 GB of heap memory.

This is useful because the XFastTrie maintains multiple hash tables containing integer prefixes.

## Implementation Notes

I created a standalone implementation rather than directly modifying the textbook's generic XFastTrie class.

The implementation maintains hash tables at every prefix depth, following the main idea of the XFastTrie.

Cached minimum and maximum values are used instead of the original jump pointers and linked list.

The baseline find(x) method uses binary search over prefix levels and maintains O(log w) expected time, but it is not an exact copy of the textbook implementation.

Java long values are used to represent unsigned 32-bit integers.

The implementation assumes expected constant-time hash table lookups when establishing its theoretical complexity bounds.

## Conclusion

For this exercise, I successfully implemented two distance-sensitive search algorithms for an XFastTrie.

The first algorithm uses progressively larger prefix blocks to achieve:

    O(1 + log d(x))

expected search time.

The second algorithm combines exponential search and binary search to achieve:

    O(1 + log log d(x))

expected search time.

Both algorithms begin by checking the deepest hash table for an exact match.

Checking adjacent prefix blocks allows the algorithms to efficiently handle nearby integers that do not share long binary prefixes.

All 35 tests passed successfully, including large input tests containing up to 160,000 randomly generated integers.

The findLogLog(x) method was the fastest in four out of five large input tests.

For the largest input, it reduced search execution time by approximately 49.82% compared to the original-style search method.

The theoretical analysis establishes that both modified search algorithms satisfy the expected time complexity requirements of Exercise 13.4.
