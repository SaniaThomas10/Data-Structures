
## Exercise 11.3 - Quicksort Worst-Case Input

### Problem

Some implementations of quickSort(a, i, n, c) always use a[i] as a pivot. Give an example of an input array of length n in which such an implementation would perform n(n - 1)/2 comparisons.

### Solution

An example is an array sorted in descending order:

```text
[n, n-1, n-2, ..., 2, 1]
```

For example, consider the following array:

```text
[5, 4, 3, 2, 1]
```

When the first element is always selected as the pivot, and partitioning preserves the descending order of the remaining elements, the pivot will always be the largest element.

This results in unbalanced partitions, where one partition contains all the remaining elements and the other partition is empty.

| Remaining Elements | Pivot | Comparisons |
|--------------------|-------|-------------|
| [5, 4, 3, 2, 1] | 5 | 4 |
| [4, 3, 2, 1] | 4 | 3 |
| [3, 2, 1] | 3 | 2 |
| [2, 1] | 2 | 1 |
| [1] | None | 0 |
| Total | | 10 |

### Complexity Analysis

The total number of comparisons between distinct elements is:

(n - 1) + (n - 2) + ... + 2 + 1

Using the arithmetic series formula:

n(n - 1)/2

For an array containing five elements:

5(5 - 1)/2 = 10 comparisons

Therefore, the worst-case time complexity is O(n²), and the recursion stack requires O(n) space.

This demonstrates why always selecting the first element as the pivot can be inefficient. Randomly selecting the pivot, as done in the textbook's quicksort algorithm, reduces the likelihood of consistently producing unbalanced partitions.


## Exercise 11.8 - Heap-Sort Worst-Case Comparisons

### Problem

Describe an input array that causes heap-sort to perform at least:

2n log₂(n) - O(n)

comparisons. Justify your answer.

### Solution

An example is an array representing a specially constructed min-heap in which each removal causes the replacement element to travel almost the entire height of the heap.

We can construct this array by reversing the heap removal operation.

Starting with a one-element heap, repeatedly perform the following steps:

1. Identify the position where the next node would be added.
2. Move the value at the parent of that position into the new node.
3. Move the values along the path from the root to that parent down by one position.
4. Insert a new minimum value at the root.

For example, starting with the value 0, this construction produces:

```text id="4euk3b"
[0]

[-1, 0]

[-2, 0, -1]

[-3, -2, -1, 0]

[-4, -3, -1, 0, -2]

[-5, -3, -4, 0, -2, -1]

[-6, -3, -5, 0, -2, -1, -4]
```

Continuing this process produces a valid min-heap of length n.

When heap-sort removes the minimum element, the last element is moved to the root. The trickleDown() operation then reverses the path used during construction.

This forces the replacement element to travel to a node near the bottom of the heap.

### Justification

At most levels of the heap, trickleDown() performs two comparisons:

1. A comparison involving one child.
2. A comparison involving the other child.

For a heap containing k elements, its height is approximately log₂(k).

Since the replacement element travels almost the entire height, the number of comparisons during each removal is at least:

2 log₂(k) - O(1)

Heap-sort repeatedly removes elements until only one element remains.

Therefore, the total number of comparisons is at least:

2 log₂(n) + 2 log₂(n - 1) + ... + 2 log₂(2) - O(n)

Using the logarithm product rule:

2 log₂(n!) - O(n)

Using Stirling's approximation:

log₂(n!) = n log₂(n) - O(n)

Substituting gives:

2n log₂(n) - O(n)

Therefore, the constructed input array causes heap-sort to perform at least the required number of comparisons.

### Complexity

| Operation | Complexity |
|-----------|------------|
| Building the heap | O(n) |
| Individual removal | O(log n) |
| Total sorting time | O(n log n) |
| Worst-case comparison lower bound | 2n log₂(n) - O(n) |

This demonstrates that although heap-sort guarantees O(n log n) running time, certain input arrays can force it to perform approximately two comparisons per level during nearly every removal.
