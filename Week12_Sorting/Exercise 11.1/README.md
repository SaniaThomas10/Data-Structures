
# Exercise 11.1 - Sorting Algorithms

## Problem Description

Demonstrate the execution of Merge Sort, Heap Sort, and Quick Sort on the following array:

[1, 7, 4, 6, 2, 8, 3, 5]

## Merge Sort

Merge Sort works by recursively splitting the array into smaller subarrays until each subarray contains one element. The subarrays are then merged back together in sorted order.

The final sorted array is:

[1, 2, 3, 4, 5, 6, 7, 8]

### Time Complexity

- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n log n)

## Heap Sort

Heap Sort starts by converting the original array into a min-heap.

The resulting min-heap is:

[1, 2, 3, 5, 7, 8, 4, 6]

The smallest element is repeatedly moved to the end of the remaining heap, and the heap is reorganized after each removal.

This produces the following array in descending order:

[8, 7, 6, 5, 4, 3, 2, 1]

The array is then reversed to produce the final sorted array:

[1, 2, 3, 4, 5, 6, 7, 8]

### Time Complexity

- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n log n)

## Quick Sort

Quick Sort works by selecting a pivot and partitioning the array into elements smaller and larger than the pivot.

For my example, I selected 5 as the initial pivot. I then used 2, 7, and 3 as pivots for the remaining subarrays.

This process continues until all elements are in sorted order.

The final sorted array is:

[1, 2, 3, 4, 5, 6, 7, 8]

### Time Complexity

- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n²)

## Complexity Comparison

| Sorting Algorithm | Best Case | Average Case | Worst Case |
|-------------------|-----------|--------------|------------|
| Merge Sort | O(n log n) | O(n log n) | O(n log n) |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) |

## Handwritten Solution

The following image shows my handwritten execution of all three sorting algorithms, including the splitting, merging, heap construction, heap removal, and pivot partitioning steps.

![Exercise 11.1](Exercise%2011.1.jpg)

## Conclusion

All three sorting algorithms successfully sorted the original array. Although they produced the same result, each algorithm used a different approach. Merge Sort used splitting and merging, Heap Sort used a min-heap, and Quick Sort used pivots and partitioning.

This exercise helped me understand how each sorting algorithm works and how their approaches differ.
