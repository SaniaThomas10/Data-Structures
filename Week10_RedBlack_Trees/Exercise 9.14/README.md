
# Exercise 9.14 - SSet Performance Comparison

## Problem

Design and implement a series of experiments that compare the relative performance of find(x), add(x), and remove(x) for the SSet implementations SkiplistSSet, ScapegoatTree, Treap, and RedBlackTree.

Include multiple test scenarios, such as random data, sorted data, random removal order, and sorted removal order.

## My Solution

For this exercise, I wanted to see how the four SSet implementations compared to each other when performing the same operations under different conditions.

The four implementations I tested were:

- SkiplistSSet
- ScapegoatTree
- Treap
- RedBlackTree

Although all four implementations have logarithmic performance guarantees, I wanted to see whether certain data structures performed better depending on how the data was inserted, searched for, and removed.

I used the implementations provided by the textbook and created a Main.java file that runs the experiments, measures execution times, and checks that each operation works correctly.

## Experimental Design

I tested five different data sizes:

- 10,000 elements
- 20,000 elements
- 40,000 elements
- 80,000 elements
- 160,000 elements

For each data size, I tested six different scenarios.

| Scenario | Add Order | Find Order | Remove Order |
|----------|-----------|------------|--------------|
| 1 | Random | Random | Random |
| 2 | Sorted | Sorted | Sorted |
| 3 | Sorted | Random | Random |
| 4 | Random | Sorted | Sorted |
| 5 | Reverse Sorted | Random | Reverse Sorted |
| 6 | Sorted | Random | Reverse Sorted |

To make the comparison as fair as possible, each implementation received the same data in the same order.

I also repeated each experiment three times and used the median execution time for each operation. This helped reduce the effect of unusually fast or slow measurements.

Before recording the results, I ran smaller experiments to warm up the JVM.

## Time Complexity

| Implementation | Add | Find | Remove |
|----------------|-----|------|--------|
| SkiplistSSet | O(log n) expected | O(log n) expected | O(log n) expected |
| ScapegoatTree | O(log n) amortized | O(log n) worst-case | O(log n) amortized |
| Treap | O(log n) expected | O(log n) expected | O(log n) expected |
| RedBlackTree | O(log n) worst-case | O(log n) worst-case | O(log n) worst-case |

Even though these implementations have similar theoretical time complexities, they use different methods to maintain their structures.

SkiplistSSet uses multiple levels of linked nodes, ScapegoatTree rebuilds unbalanced subtrees, Treap uses randomized priorities and rotations, and RedBlackTree uses rotations and color changes.

These differences can affect their actual performance.

## Actual Test Results

The following tables show the results from my largest experiments, where each implementation processed 160,000 elements.

All execution times are measured in milliseconds. The total is the sum of the median times for add, find, and remove.

### Scenario 1 - Random Add, Find, and Remove

| Implementation | Add (ms) | Find (ms) | Remove (ms) | Total (ms) |
|----------------|----------|-----------|-------------|------------|
| SkiplistSSet | 168.3796 | 220.6498 | 181.8208 | 570.8502 |
| ScapegoatTree | 84.7394 | 112.8486 | 133.8502 | 331.4382 |
| Treap | 98.1374 | 203.2626 | 219.1693 | 520.5693 |
| RedBlackTree | 153.9735 | 125.6507 | 139.0869 | 418.7111 |

ScapegoatTree performed the best in this scenario. It had the fastest insertion, searching, and removal times.

I found this interesting because ScapegoatTree was much slower when inserting sorted data in some of the other scenarios.

### Scenario 2 - Sorted Add, Find, and Remove

| Implementation | Add (ms) | Find (ms) | Remove (ms) | Total (ms) |
|----------------|----------|-----------|-------------|------------|
| SkiplistSSet | 50.6860 | 43.7462 | 30.0309 | 124.4631 |
| ScapegoatTree | 342.0420 | 29.9248 | 26.0310 | 397.9978 |
| Treap | 33.5986 | 30.5878 | 20.9094 | 85.0958 |
| RedBlackTree | 50.9661 | 33.1384 | 45.2419 | 129.3464 |

Treap had the fastest overall time in this scenario.

ScapegoatTree had the fastest searching time, but its insertion time was significantly slower than the other implementations. This is consistent with the additional rebuilding work required when inserting sorted data.

### Scenario 3 - Sorted Add, Random Find, and Random Remove

| Implementation | Add (ms) | Find (ms) | Remove (ms) | Total (ms) |
|----------------|----------|-----------|-------------|------------|
| SkiplistSSet | 45.7059 | 134.2543 | 148.9189 | 328.8791 |
| ScapegoatTree | 213.2960 | 128.4953 | 150.5162 | 492.3075 |
| Treap | 15.9566 | 103.7107 | 111.8618 | 231.5291 |
| RedBlackTree | 49.9735 | 104.6452 | 101.5297 | 256.1484 |

Treap performed the best overall, especially when inserting sorted elements.

However, RedBlackTree had the fastest removal time when the elements were removed randomly.

### Scenario 4 - Random Add, Sorted Find, and Sorted Remove

| Implementation | Add (ms) | Find (ms) | Remove (ms) | Total (ms) |
|----------------|----------|-----------|-------------|------------|
| SkiplistSSet | 157.2678 | 41.2957 | 26.8040 | 225.3675 |
| ScapegoatTree | 97.8380 | 35.6960 | 36.3757 | 169.9097 |
| Treap | 109.7207 | 33.9793 | 21.8334 | 165.5334 |
| RedBlackTree | 86.6540 | 22.0166 | 25.9723 | 134.6429 |

RedBlackTree performed the best overall in this scenario. It had the fastest insertion and searching times, while Treap had the fastest removal time.

### Scenario 5 - Reverse Sorted Add, Random Find, and Reverse Sorted Remove

| Implementation | Add (ms) | Find (ms) | Remove (ms) | Total (ms) |
|----------------|----------|-----------|-------------|------------|
| SkiplistSSet | 31.7188 | 234.8585 | 55.5161 | 322.0934 |
| ScapegoatTree | 485.4776 | 200.4444 | 24.6922 | 710.6142 |
| Treap | 23.9634 | 159.0185 | 17.1782 | 200.1601 |
| RedBlackTree | 65.2321 | 152.4385 | 38.4650 | 256.1356 |

Treap had the fastest overall time, as well as the fastest insertion and removal times.

ScapegoatTree struggled with reverse sorted insertion, taking 485.4776 milliseconds to insert the elements compared to only 23.9634 milliseconds for Treap.

### Scenario 6 - Sorted Add, Random Find, and Reverse Sorted Remove

| Implementation | Add (ms) | Find (ms) | Remove (ms) | Total (ms) |
|----------------|----------|-----------|-------------|------------|
| SkiplistSSet | 55.6906 | 261.2452 | 70.2173 | 387.1531 |
| ScapegoatTree | 476.0388 | 195.7064 | 35.0106 | 706.7558 |
| Treap | 26.4227 | 209.0564 | 27.6029 | 263.0820 |
| RedBlackTree | 59.1355 | 177.9613 | 40.7212 | 277.8180 |

Treap performed the best overall once again. RedBlackTree had the fastest searching time, but Treap made up for this with faster insertion and removal times.

## Performance as the Data Size Increased

The following table compares the total execution times for Scenario 1, where insertion, searching, and removal were all performed in random order.

| Elements | SkiplistSSet (ms) | ScapegoatTree (ms) | Treap (ms) | RedBlackTree (ms) |
|----------|-------------------|--------------------|------------|-------------------|
| 10,000 | 23.6705 | 21.7100 | 19.8514 | 17.8177 |
| 20,000 | 45.0087 | 35.4268 | 36.0186 | 33.7293 |
| 40,000 | 108.3964 | 55.0125 | 91.2140 | 58.6131 |
| 80,000 | 327.0918 | 131.8030 | 230.3019 | 144.5956 |
| 160,000 | 570.8502 | 331.4382 | 520.5693 | 418.7111 |

As the number of elements increased, the execution times generally increased as well.

RedBlackTree performed the best for the two smallest data sizes, but ScapegoatTree performed the best for the three larger data sizes in this scenario.

Since each experiment performs n insertions, n searches, and n removals, the expected or amortized total running time is O(n log n), depending on the implementation.

## Overall Comparison

The following table shows which implementation performed the best for each operation when testing 160,000 elements.

| Scenario | Fastest Add | Fastest Find | Fastest Remove | Fastest Overall |
|----------|-------------|--------------|----------------|-----------------|
| 1 | ScapegoatTree | ScapegoatTree | ScapegoatTree | ScapegoatTree |
| 2 | Treap | ScapegoatTree | Treap | Treap |
| 3 | Treap | Treap | RedBlackTree | Treap |
| 4 | RedBlackTree | RedBlackTree | Treap | RedBlackTree |
| 5 | Treap | RedBlackTree | Treap | Treap |
| 6 | Treap | RedBlackTree | Treap | Treap |

### SkiplistSSet

SkiplistSSet worked correctly in every experiment, but it generally had slower execution times than the other implementations.

It performed noticeably better when the data was sorted compared to when all operations were performed randomly.

Although it did not have the fastest overall time in any of the largest experiments, it still provides expected O(log n) performance.

### ScapegoatTree

ScapegoatTree had some of the most noticeable differences in performance depending on the order of the data.

It performed extremely well when the data was completely random, but it struggled when inserting sorted or reverse sorted elements.

I believe the rebuilding process contributed to the slower insertion times because the tree has to rebuild subtrees when they become too unbalanced.

### Treap

Treap was the fastest overall implementation in four of the six scenarios at the largest data size.

It performed especially well when inserting sorted and reverse sorted data. Its randomized priorities allow it to maintain an expected balanced structure without depending on the order in which the keys are inserted.

Based on my experiments, Treap was particularly effective for ordered insertion and removal.

### RedBlackTree

RedBlackTree performed consistently well across the different scenarios.

It was especially effective at searching and performed well with both random and sorted data.

One advantage of RedBlackTree is that it guarantees O(log n) worst-case performance for insertion, searching, and removal, rather than relying on expected or amortized performance.

Although it was not always the fastest implementation, it provided a good balance between performance and predictable running time.

## Testing and Verification

For every benchmark run, my program checked that:

- Every element was successfully inserted.
- The data structure contained the correct number of elements after insertion.
- Every search returned the correct element.
- Every element was successfully removed.
- The data structure was empty after all removals.

### Final Testing Results

- SSet implementations tested: 4
- Data sizes tested: 5
- Scenarios tested: 6
- Repetitions per experiment: 3
- Benchmark combinations: 120
- Total benchmark runs: 360
- Successful benchmark runs: 360
- Failed benchmark runs: 0

All 360 benchmark runs passed successfully.

## Changes to the Textbook Code

While working on this exercise, I made a small change to the remove() method in ScapegoatTree.java.

The original implementation attempted to rebuild the tree after removing the last element, which could cause a NullPointerException because the root was null.

I updated the method to check whether the tree was empty before attempting to rebuild it.

```java
public boolean remove(T x) {
    if (super.remove(x)) {
        if (n == 0) {
            q = 0;
        } else if (2 * n < q) {
            rebuild(r);
            q = n;
        }
        return true;
    }
    return false;
}
```

This prevents the program from attempting to rebuild an empty tree. The main balancing algorithm remains unchanged.

## Folder Structure

```text
Exercise 9.14/
├── ods/
│   ├── BinaryTree.java
│   ├── BinarySearchTree.java
│   ├── DefaultComparator.java
│   ├── SSet.java
│   ├── SkiplistSSet.java
│   ├── ScapegoatTree.java
│   ├── Treap.java
│   ├── RedBlackTree.java
│   ├── Utils.java
│   ├── BinaryHeap.java
│   └── Factory.java
├── Main.java
├── results.csv
└── README.md
```

## How to Compile and Run

From inside the Exercise 9.14 folder, run:

```powershell
javac Main.java ods/*.java
java Main
```

The program displays the execution times in the terminal and automatically generates a results.csv file containing all 120 benchmark combinations.

## Complete Results

The complete experimental results, including all five data sizes and six scenarios, can be found in the following file:

[View Complete Experimental Results](results.csv)

## Experimental Limitations

The execution times may vary depending on the computer, JVM warm-up, garbage collection, and other processes running during the experiments.

The randomized input orders were generated using fixed seeds, but Treap and SkiplistSSet also use their own internal random generators.

The experiments only tested searches for existing elements. Testing unsuccessful searches or alternating between insertion and removal could produce different results.

The measured execution times also include basic correctness checks.

Because of these factors, the results show how the implementations performed during my experiments rather than proving that one implementation will always be faster than another.

## Conclusion

This exercise helped me understand that having the same theoretical time complexity does not necessarily mean that different data structures will perform the same in practice.

Before running these experiments, I expected the four implementations to perform somewhat similarly because they all provide logarithmic performance guarantees. However, the results showed that the order of the data can make a significant difference.

Treap performed the best overall in four of the six scenarios when testing 160,000 elements. ScapegoatTree performed particularly well with completely random data, while RedBlackTree provided consistent performance and was especially effective at searching.

The biggest difference I noticed was how much slower ScapegoatTree became when inserting sorted or reverse sorted data compared to random data.

Overall, I learned that choosing a data structure depends not only on its theoretical time complexity but also on the type of data being processed and which operations will be performed most frequently.

All 360 benchmark runs passed successfully.
