
# Pair Problem – I Can Guess the Data Structure! (UVa 11995)

## Problem Description

The goal of this problem is to determine which data structure is being used based on a sequence of insertion and removal operations.

The three possible data structures are:

- Stack: Last-In, First-Out (LIFO).
- Queue: First-In, First-Out (FIFO).
- Priority Queue: Removes the largest element first.

If none of these data structures match the given operations, the program should output "impossible". If more than one data structure matches, the program should output "not sure".

## Solution Approach

For this problem, I used Java's built-in Stack, Queue, and PriorityQueue. Instead of trying to determine which data structure is being used beforehand, I simulated the operations on all three data structures at the same time.

I used three boolean variables to keep track of whether each data structure was still a possible answer.

Whenever an insertion operation occurs, I insert the value into all three data structures. Whenever a removal operation occurs, I check whether each remaining possible data structure returns the expected value.

If a data structure returns the wrong value or is empty when a removal is requested, it is eliminated as a possible answer.

I also used Collections.reverseOrder() for the priority queue because Java's default priority queue removes the smallest element first, while this problem requires the largest element to be removed first.

## Algorithm

1. Read the number of operations in the test case.
2. Create an empty stack, queue, and max-priority queue.
3. Set all three boolean variables to true.
4. Process each operation:
   - If the operation is 1, insert the value into all three data structures.
   - If the operation is 2, compare the removed value from each remaining possible data structure with the expected value.
   - Eliminate any data structure that does not match.
5. Count how many data structures are still possible.
6. Print the appropriate result.
7. Repeat until the end of the input file is reached.

## Possible Results

| Condition | Output |
|-----------|--------|
| Only the stack matches | stack |
| Only the queue matches | queue |
| Only the priority queue matches | priority queue |
| No data structures match | impossible |
| More than one matches | not sure |

## Sample Input

```text
6
1 1
1 2
1 3
2 1
2 2
2 3
6
1 1
1 2
1 3
2 3
2 2
2 1
2
1 1
2 2
4
1 2
1 1
2 1
2 2
7
1 2
1 5
1 1
1 3
2 5
1 4
2 4
```

## Expected Output

```text
queue
not sure
impossible
stack
priority queue
```

## Example Walkthrough

For the first test case, the values 1, 2, and 3 are inserted in that order.

The expected removal order is 1, 2, and 3.

| Data Structure | Removal Order | Matches |
|----------------|---------------|---------|
| Stack | 3, 2, 1 | No |
| Queue | 1, 2, 3 | Yes |
| Priority Queue | 3, 2, 1 | No |

Since the queue is the only data structure that matches the expected removal order, the program outputs "queue".

## Time Complexity

Let n represent the number of operations in a test case.

| Operation | Time Complexity |
|-----------|-----------------|
| Stack insertion | O(1) amortized |
| Stack removal | O(1) |
| Queue insertion | O(1) |
| Queue removal | O(1) |
| Priority queue insertion | O(log n) amortized |
| Priority queue removal | O(log n) |

The priority queue has the highest running time of the three data structures. Since there are n operations, the total running time is O(n log n) for n >= 2.

## Space Complexity

The space complexity is O(n) because each of the three data structures can store up to n elements.

Even though three separate data structures are used, O(3n) simplifies to O(n).

## Efficiency

According to the problem, each test case contains at most 1,000 operations.

Using a priority queue allows the program to efficiently remove the largest element without searching through every stored value. The stack and queue also allow insertions and removals in constant amortized time.

Simulating all three data structures in a single pass makes this approach efficient enough for the given input constraints.

## How to Compile and Run

From the I Can Guess the Data Structure folder, run the following commands:

```bash
cd Solution
javac Main.java
java Main < ../input.txt
```

## Testing

The sample input provided by the problem covers all five possible outputs:

- queue
- not sure
- impossible
- stack
- priority queue

These test cases are useful because they check whether the program can correctly identify a single data structure, recognize multiple possibilities, and eliminate all three possibilities when necessary.

## Conclusion

This problem demonstrates the differences between stacks, queues, and priority queues. Although all three data structures support insertion and removal operations, they differ in the order in which elements are removed.

By simulating all three data structures at the same time, I was able to develop a solution that determines which data structures match the given operations without having to process the input multiple times.

The solution has a time complexity of O(n log n) and a space complexity of O(n).
