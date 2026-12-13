
# Pair Problem – Argus (UVa 1203)

## Problem Description

The Argus problem involves scheduling queries that return results at different time intervals. Each query has a unique ID and a period that determines how often it returns a result.

The goal is to determine the first K queries that return results. If two or more queries are scheduled to return results at the same time, the query with the smaller ID must be processed first.

## Solution Approach

For this problem, I used Java's PriorityQueue, which acts as a min-heap. I chose this data structure because it allows me to efficiently find the query with the earliest execution time without having to search through every registered query.

I created a Query class that stores three values:

- id: The unique identification number of the query.
- period: The interval between executions.
- nextTime: The next scheduled execution time.

The priority queue compares queries based on their next execution time. If two queries have the same execution time, it compares their IDs instead.

After removing a query from the priority queue, I print its ID, increase its next execution time by its period, and insert it back into the priority queue. This process repeats until K results have been printed.

## Algorithm

1. Create an empty priority queue.
2. Read each registration instruction until the "#" symbol is reached.
3. Add each registered query to the priority queue.
4. Read the value of K.
5. Repeat K times:
   - Remove the query with the earliest execution time.
   - Print its ID.
   - Increase its next execution time by its period.
   - Insert the query back into the priority queue.

## Sample Input

```text
Register 2004 200
Register 2005 300
#
5
```

## Sample Output

```text
2004
2005
2004
2004
2005
```

## Example Walkthrough

| Execution Time | Query ID | Next Execution Time |
|----------------|----------|---------------------|
| 200            | 2004     | 400                 |
| 300            | 2005     | 600                 |
| 400            | 2004     | 600                 |
| 600            | 2004     | 800                 |
| 600            | 2005     | 900                 |

At time 600, both queries are scheduled to return results. Query 2004 is processed first because its ID is smaller than 2005.

## Time Complexity

Let n represent the number of registered queries and K represent the number of requested results.

- Registering all queries: O(n log n)
- Removing a query: O(log n)
- Reinserting a query: O(log n)
- Processing K results: O(K log n)

The total time complexity is O((n + K) log n), for n >= 2. When there is only one registered query, the running time is O(1 + K).

## Space Complexity

The space complexity is O(n) because the priority queue stores one object for each registered query. Whenever a query is removed, it is updated and inserted back into the queue.

## Efficiency

According to the problem, there can be up to 1,000 registered queries and 10,000 requested results.

Since the priority queue contains at most 1,000 elements, each insertion or removal takes logarithmic time. This is much more efficient than searching through all registered queries every time a result needs to be returned.

## How to Compile and Run

From the Argus folder, run the following commands:

```bash
cd Solution
javac Main.java
java Main < ../input.txt
```

## Testing and Results

I compiled and ran the program using the sample input provided in the problem. The program successfully produced the expected output.

The sample also tested whether queries with the same execution time were processed in ascending order of their IDs.

The solution was tested locally. No online judge submission was performed.

## Conclusion

This problem demonstrates how a heap can be used to efficiently schedule recurring events. Using a priority queue allowed me to process queries in the correct order without repeatedly searching through every registered query.

The solution meets the problem requirements and successfully handles queries that have the same execution time.
