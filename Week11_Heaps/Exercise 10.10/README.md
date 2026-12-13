
# Exercise 10.10 – Finding the kth Smallest Value

## Solution

To find the kth smallest value in a BinaryHeap or MeldableHeap, I would use a second min-heap to keep track of the nodes that could contain the next smallest value. This allows me to find the kth smallest value without modifying the original heap or sorting all of its elements.

First, I would add the root of the original heap to the second heap. I would then remove the smallest node from the second heap and add its children, if it has any. I would repeat this process until I have removed k nodes. The kth node removed would contain the value I am looking for.

## Example

Suppose we want to find the 4th smallest value in the following heap:

```text
          4
        /   \
       9     8
      / \   / \
     17 26 50 16
```

| Step | Removed Value | Remaining Candidates |
|------|---------------|----------------------|
| Initial | None | 4 |
| 1 | 4 | 8, 9 |
| 2 | 8 | 9, 16, 50 |
| 3 | 9 | 16, 17, 26, 50 |
| 4 | 16 | Stop |

The fourth smallest value is 16.

## Time Complexity

Each time a node is removed from the second heap, at most two children are added. Since this process is repeated k times, the second heap will contain at most O(k) elements.

Adding and removing elements from the second heap takes O(log k) time. Since we repeat the process k times, the total running time is O(k log k).

The space complexity is O(k) because we only need to store the candidate nodes in the second heap.

## Conclusion

This approach works because every parent in a min-heap is smaller than or equal to its children. By using a second min-heap, we can visit the elements in increasing order and stop once we reach the kth smallest value.

This solution works for both BinaryHeap and MeldableHeap, leaves the original heap unchanged, and meets the required O(k log k) running time.

The solution assumes that k is between 1 and the number of elements in the original heap. Duplicate values are counted separately. When k = 1, the root can be returned in O(1) time.
