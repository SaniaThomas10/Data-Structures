
# Exercise 11.2 - Merge-Sort on a DLList

## Problem

Implement a version of the merge-sort algorithm that sorts a DLList without using an auxiliary array.

See Exercise 3.13 of Open Data Structures.

## 1. Solution

For this exercise, I modified the DLList implementation from the textbook to support merge-sort without using an auxiliary array.

The original merge-sort algorithm creates additional arrays when dividing the elements into smaller groups. However, since a DLList is a doubly linked list, I can divide and merge the list by changing the next and prev references of the existing nodes.

This allows the algorithm to sort the list without copying elements into additional arrays or creating new linked-list nodes.

My implementation uses three main methods:

- sort()
- mergeSort()
- merge()

## 2. Implementation

### sort()

The sort() method is responsible for preparing the linked list for merge-sort and restoring its circular structure afterward.

First, I check whether the list contains fewer than two elements. If it does, the list is already sorted.

Next, I temporarily disconnect the linked list from its dummy node.

```java
Node head = dummy.next;

dummy.prev.next = null;
head.prev = null;
```

This converts the circular doubly linked list into a regular doubly linked list with a beginning and an end.

I then call mergeSort() to sort the nodes.

```java
head = mergeSort(head, c);
```

After sorting, I reconnect the first and last nodes to the dummy node to restore the original circular structure.

### mergeSort()

The mergeSort() method recursively divides the linked list into two halves.

Since a linked list does not provide constant-time access to its middle element, I use two references called slow and fast.

The slow reference moves one node at a time, while the fast reference moves two nodes at a time.

```java
Node slow = head;
Node fast = head.next;

while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
```

When the fast reference reaches the end of the list, the slow reference identifies where the list should be divided.

I then separate the two halves by changing their references.

```java
Node right = slow.next;

slow.next = null;
right.prev = null;
```

Both halves are recursively sorted and then merged together.

```java
Node leftSorted = mergeSort(head, c);
Node rightSorted = mergeSort(right, c);

return merge(leftSorted, rightSorted, c);
```

### merge()

The merge() method combines two sorted linked lists into one sorted linked list.

Instead of copying elements into an auxiliary array, the method selects the smaller node and connects it to the end of the merged list.

```java
if (b == null ||
        (a != null && c.compare(a.x, b.x) <= 0)) {

    u = a;
    a = a.next;

} else {

    u = b;
    b = b.next;
}
```

The next and prev references are updated to maintain the doubly linked list structure.

```java
u.prev = tail;

if (tail == null) {
    head = u;
} else {
    tail.next = u;
}

tail = u;
```

When two elements are equal, the algorithm selects the node from the left half first. This preserves their original relative order and makes the algorithm stable.

## 3. Example Execution

Original linked list:

```text
1 <-> 7 <-> 4 <-> 6 <-> 2 <-> 8 <-> 3 <-> 5
```

### Step 1: Divide the list

```text
[1, 7, 4, 6]    [2, 8, 3, 5]
```

### Step 2: Continue dividing

```text
[1, 7]    [4, 6]    [2, 8]    [3, 5]
```

### Step 3: Divide into individual nodes

```text
[1] [7] [4] [6] [2] [8] [3] [5]
```

### Step 4: Merge sorted pairs

```text
[1, 7]    [4, 6]    [2, 8]    [3, 5]
```

### Step 5: Merge sorted halves

```text
[1, 4, 6, 7]    [2, 3, 5, 8]
```

### Step 6: Final sorted list

```text
1 <-> 2 <-> 3 <-> 4 <-> 5 <-> 6 <-> 7 <-> 8
```

Although the example uses brackets to illustrate the groups, the actual implementation does not create any arrays. Each group represents a portion of the linked list.

## 4. Complexity Analysis

### Time Complexity

Let n represent the number of elements in the doubly linked list.

Finding the middle of the linked list requires O(n) time because the algorithm must traverse the nodes using the slow and fast references.

Merging two sorted linked lists also requires O(n) time because each node is processed once during the merge.

The recurrence relation is:

T(n) = 2T(n/2) + O(n)

Since the list is repeatedly divided into two halves, there are approximately log n levels of recursion.

Each level requires O(n) total work.

Therefore:

T(n) = O(n log n)

The best-case, average-case, and worst-case time complexities are all O(n log n).

Even if the list is already sorted, the algorithm still divides and merges the list.

### Space Complexity

The modified merge-sort algorithm does not allocate auxiliary arrays or create additional linked-list nodes.

Instead, it rearranges the existing nodes using their next and prev references.

Each individual merge operation requires O(1) additional space.

However, the recursive mergeSort() method requires stack space. Since the list is divided in half during each recursive call, the maximum recursion depth is O(log n).

Therefore, the total auxiliary space complexity is:

O(log n)

### Complexity Comparison

| Property | Array Merge-Sort | DLList Merge-Sort |
|----------|------------------|-------------------|
| Best-case time | O(n log n) | O(n log n) |
| Average-case time | O(n log n) | O(n log n) |
| Worst-case time | O(n log n) | O(n log n) |
| Auxiliary space | O(n) | O(log n) |
| Auxiliary arrays | Yes | No |
| Stable | Yes | Yes |
| Creates new linked-list nodes | N/A | No |

The main advantage of this implementation is that it reduces the auxiliary space requirement while maintaining the same time complexity as traditional merge-sort.

## 5. Testing

I created a Main.java file to test the modified DLList implementation using different types of input.

The tests verify:

- Correct ascending order.
- Preservation of the original list size.
- Correct forward traversal.
- Correct backward traversal.
- Handling of empty lists.
- Handling of duplicate elements.
- Handling of negative numbers.
- Performance on large randomly generated lists.

Arrays are used in Main.java only to generate test data and verify the results. They are not used by the modified merge-sort algorithm.

## 6. Experimental Results

### Basic Tests

| Test | Original List | Sorted List | Time (ms) | Result |
|------|---------------|-------------|-----------|--------|
| Empty List | [] | [] | 0.5374 | Passed |
| Single Element | [5] | [5] | 0.0014 | Passed |
| Example List | [1,7,4,6,2,8,3,5] | [1,2,3,4,5,6,7,8] | 0.0494 | Passed |
| Already Sorted | [1,2,3,4,5] | [1,2,3,4,5] | 0.0121 | Passed |
| Reverse Sorted | [5,4,3,2,1] | [1,2,3,4,5] | 0.0143 | Passed |
| Duplicate Elements | [4,2,4,1,2,3] | [1,2,2,3,4,4] | 0.0203 | Passed |
| Negative Numbers | [-5,3,-2,0,1] | [-5,-2,0,1,3] | 0.0173 | Passed |

### Large Input Tests

The large input tests use randomly generated integers and a fixed random seed of 42.

| Number of Elements | Sorting Time (ms) | Result |
|-------------------:|------------------:|--------|
| 10,000 | 16.7671 | Passed |
| 20,000 | 9.4448 | Passed |
| 40,000 | 18.8513 | Passed |
| 80,000 | 129.3502 | Passed |
| 160,000 | 105.4995 | Passed |

### Final Terminal Output

```text
--------------------------------
Total tests passed: 12
All tests passed.
```

All 12 tests passed successfully.

The algorithm correctly sorted lists containing up to 160,000 elements without using an auxiliary array during the sorting process.

## 7. Performance Analysis

The experimental results generally show that the sorting time increases as the number of elements increases.

However, the execution times do not increase consistently for every input size.

For example, sorting 20,000 elements was faster than sorting 10,000 elements. Similarly, sorting 160,000 elements was faster than sorting 80,000 elements.

These differences may be caused by factors such as:

- Java Virtual Machine warm-up.
- Just-in-time compilation.
- Garbage collection.
- CPU scheduling.
- Memory and cache performance.

Since each input size was measured only once, these results should not be treated as precise benchmarks.

The theoretical time complexity remains O(n log n), regardless of these variations in measured execution time.

## 8. Additional Modifications

During my initial testing, I encountered an IndexOutOfBoundsException when attempting to sort an empty list.

The original listIterator() method did not allow an iterator to be created at index n.

I corrected the original condition:

```java
if (i < 0 || i > n - 1)
```

To:

```java
if (i < 0 || i > n)
```

This allows an iterator to be created for an empty list and at the end of a nonempty list.

I also implemented an overridden sort() method to ensure that Java uses my linked-list merge-sort algorithm instead of its default array-based sorting method.

After making these corrections, all 12 tests passed successfully.

## Folder Structure

```text
Week12_Sorting/
└── Exercise 11.2/
    ├── ods/
    │   └── DLList.java
    ├── Main.java
    └── README.md
```

## How to Compile and Run

From inside the Exercise 11.2 folder, run:

```powershell
javac ods/DLList.java Main.java
java Main
```

## Conclusion

This exercise helped me understand how merge-sort can be adapted to work with a doubly linked list instead of an array.

By changing the next and prev references of existing nodes, I was able to divide and merge the linked list without allocating auxiliary arrays or creating additional nodes.

My implementation maintains the O(n log n) time complexity of traditional merge-sort while reducing the auxiliary space complexity from O(n) to O(log n).

The implementation is also stable because elements with equal values maintain their original relative order during merging.

Overall, my implementation successfully passed all 12 tests, including randomly generated linked lists containing up to 160,000 elements.
