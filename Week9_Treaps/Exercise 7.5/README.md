# Exercise 7.5 – Treap Rotation Experiment

## Problem Description

The purpose of this exercise is to experimentally confirm that the expected number of rotations performed during an add(x) operation in a Treap is O(1).

Instead of proving this mathematically using Lemma 7.2, I modified the original Treap implementation to count the number of rotations performed during each insertion.

## Implementation

I modified the original bubbleUp() method so that it returns the number of rotations performed instead of returning void.

Each time a left or right rotation occurs, the rotation counter increases by one. I also modified the add() method to keep track of the total number of rotations performed across all insertions.

The Main class creates a new empty Treap for each value of N and inserts the integers from 1 through N.

The average number of rotations is calculated using:

Average Rotations = Total Rotations / N

## Experimental Procedure

1. Create an empty Treap.
2. Insert the first N positive integers in increasing order.
3. Count the total number of rotations performed.
4. Divide the total number of rotations by N.
5. Repeat the experiment for N = 10,000, 20,000, 40,000, and 80,000.

The program also checks that every insertion succeeds and that the final size of each Treap matches N.

## Experimental Results

| N | Total Rotations | Average Rotations per Add |
|---:|---:|---:|
| 10,000 | 9,990 | 0.999000 |
| 20,000 | 19,987 | 0.999350 |
| 40,000 | 39,982 | 0.999550 |
| 80,000 | 79,991 | 0.999888 |

## Interpretation of Results

Based on my results, I noticed that even though the number of elements increased, the average number of rotations per insertion remained close to 1.

When inserting 10,000 elements, the average number of rotations was 0.999000. When I increased the number of elements to 80,000, the average was 0.999888.

Although the number of elements increased by a factor of eight, the average number of rotations barely changed.

This supports the expected O(1) number of rotations per insertion because the average does not appear to grow with the size of the Treap.

However, this does not mean that the entire add() operation takes O(1) time. Finding the correct insertion location still takes an expected O(log n) time.

## Time and Space Complexity

| Operation | Complexity |
|---|---|
| Individual rotation | O(1) |
| Expected rotations per insertion | O(1) |
| Expected search time | O(log n) |
| Expected insertion time | O(log n) |
| Expected time for N insertions | O(N log N) |
| Space complexity | O(N) |

## Files

- Treap.java – Modified Treap implementation that counts rotations.
- BinarySearchTree.java – Original textbook implementation.
- BinaryTree.java – Original textbook implementation.
- DefaultComparator.java – Original textbook comparator.
- SSet.java – Original textbook interface.
- Main.java – Runs the experiment and displays the results.
- README.md – Explains the implementation and experimental results.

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

The experiment successfully supports the expected O(1) number of rotations performed during an insertion in a Treap.

Regardless of how many elements were inserted, the average number of rotations remained approximately 1. This demonstrates that increasing the size of the Treap does not necessarily increase the average number of rotations needed to maintain the heap property.

Since the experiment uses randomly generated priorities, the exact results may differ each time the program runs. This experiment supports the theoretical result for insertion but does not directly test removal or replace a mathematical proof.