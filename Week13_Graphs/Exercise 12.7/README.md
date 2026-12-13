
# Exercise 12.7 - Strong Connectivity

## Problem

A directed graph G is strongly connected if, for every pair of vertices i and j in G, there is a path from i to j.

The goal of this exercise is to implement a method that determines whether a graph is strongly connected in O(n + m) time, where n is the number of vertices and m is the number of edges.

## Solution

For this exercise, I used Breadth-First Search (BFS) to determine whether a directed graph is strongly connected.

Instead of performing a BFS from every vertex, I only need to perform two searches.

The first BFS starts at vertex 0 and checks whether every other vertex can be reached from vertex 0. If any vertex cannot be reached, the graph is not strongly connected.

Next, I create a transpose of the original graph by reversing the direction of every edge.

I then perform another BFS starting at vertex 0 in the reversed graph. If every vertex can be reached in the reversed graph, every vertex in the original graph can reach vertex 0.

If both searches successfully visit every vertex, the graph is strongly connected.

## Algorithm

1. Check the number of vertices in the graph.
2. Return true if the graph contains zero or one vertex.
3. Perform BFS starting from vertex 0.
4. Return false if any vertex cannot be reached.
5. Create a new graph with the same number of vertices.
6. Reverse every edge from the original graph.
7. Perform BFS on the reversed graph starting from vertex 0.
8. Return true if every vertex is reached. Otherwise, return false.

## Why the Algorithm Works

The first BFS verifies that vertex 0 can reach every other vertex in the original graph.

The second BFS verifies that every vertex can reach vertex 0 in the original graph.

Therefore, for any two vertices i and j, there is a path from i to vertex 0 and from vertex 0 to j.

    i -> 0 -> j

This means that every vertex can reach every other vertex, satisfying the definition of a strongly connected graph.

## Complexity Analysis

Let:

- n = number of vertices
- m = number of directed edges

The first BFS requires O(n + m) time because each vertex is visited at most once and each outgoing edge is examined at most once.

Creating the reversed graph requires O(n) time to initialize its adjacency lists and O(m) amortized time to reverse and insert every edge.

The second BFS also requires O(n + m) time.

Therefore, the total time complexity is:

    O(n + m) + O(n + m) + O(n + m)

    = O(n + m)

The algorithm achieves the required time complexity without performing a separate search from every vertex.

### Space Complexity

The visited array and BFS queue each require O(n) space.

The reversed graph requires O(n + m) space because it contains all the original vertices and edges.

Therefore, the total auxiliary space complexity is O(n + m).

| Operation | Complexity |
|-----------|------------|
| First BFS | O(n + m) |
| Create reversed graph | O(n + m) |
| Second BFS | O(n + m) |
| Total time complexity | O(n + m) |
| Auxiliary space complexity | O(n + m) |

## Files

- `Graph.java` - Graph interface from Open Data Structures.
- `AdjacencyLists.java` - Adapted adjacency list implementation using Java's ArrayList.
- `StrongConnectivity.java` - Contains the strongly connected method and BFS helper method.
- `Main.java` - Tests the implementation and measures execution times.

## Testing

I tested the implementation using several different graph structures, including empty graphs, directed cycles, directed paths, disconnected graphs, and graphs containing isolated vertices.

### Small Graph Tests

| Test | Vertices | Edges | Expected | Actual | Time (ms) | Result |
|------|---------:|------:|----------|--------|----------:|--------|
| Empty Graph | 0 | 0 | true | true | 1.5183 | Passed |
| Single Vertex | 1 | 0 | true | true | 0.0010 | Passed |
| Directed Cycle | 3 | 3 | true | true | 0.1002 | Passed |
| Directed Path | 3 | 2 | false | false | 0.0244 | Passed |
| Disconnected Graph | 4 | 4 | false | false | 0.0285 | Passed |
| Two Connected Cycles | 6 | 7 | false | false | 0.0591 | Passed |
| Two Strongly Connected Cycles | 6 | 8 | true | true | 0.0717 | Passed |
| Isolated Vertex | 4 | 3 | false | false | 0.0893 | Passed |

### Large Graph Tests

I also tested directed cycles and directed paths with increasing numbers of vertices to evaluate the performance of the algorithm.

| Graph | Vertices | Edges | Expected | Actual | Time (ms) | Result |
|-------|---------:|------:|----------|--------|----------:|--------|
| Cycle | 10,000 | 10,000 | true | true | 14.9753 | Passed |
| Path | 10,000 | 9,999 | false | false | 5.0217 | Passed |
| Cycle | 20,000 | 20,000 | true | true | 10.1481 | Passed |
| Path | 20,000 | 19,999 | false | false | 3.7775 | Passed |
| Cycle | 40,000 | 40,000 | true | true | 17.9868 | Passed |
| Path | 40,000 | 39,999 | false | false | 8.0904 | Passed |
| Cycle | 80,000 | 80,000 | true | true | 21.9192 | Passed |
| Path | 80,000 | 79,999 | false | false | 7.5067 | Passed |
| Cycle | 160,000 | 160,000 | true | true | 21.3044 | Passed |
| Path | 160,000 | 159,999 | false | false | 13.7487 | Passed |

### Final Output

```text
--------------------------------
Total tests passed: 18
All tests passed.
```

## Analysis of Results

All 18 tests passed, and the method correctly identified whether each graph was strongly connected.

The directed cycles returned true because every vertex could reach every other vertex.

The directed paths returned false because, although vertex 0 could reach every other vertex, the other vertices could not return to vertex 0.

The largest directed cycle contained 160,000 vertices and 160,000 edges and was processed in approximately 21.30 milliseconds.

The largest directed path contained 160,000 vertices and 159,999 edges and was processed in approximately 13.75 milliseconds.

The execution times did not increase consistently with every increase in graph size. This can be affected by JVM warm-up, garbage collection, and other system processes.

The tests demonstrate that the implementation can handle large graphs efficiently. However, the theoretical complexity analysis establishes the O(n + m) time complexity rather than the execution times alone.

## How to Compile and Run

From the Exercise 12.7 directory:

```powershell
javac ods/Graph.java ods/AdjacencyLists.java StrongConnectivity.java Main.java
java Main
```

## Implementation Notes

I used BFS instead of recursive DFS to avoid potential stack overflow when processing large graphs.

I adapted the textbook's adjacency list implementation to use Java's ArrayList.

The empty graph is considered strongly connected because there are no pairs of vertices that violate the definition.

The performance tests use sparse graphs and a single timing measurement per test. Dense graphs were not included in the performance tests.

## Conclusion

For this exercise, I successfully implemented a method that determines whether a directed graph is strongly connected using two breadth-first searches and a reversed graph.

The implementation passed all 18 tests, including graphs containing up to 160,000 vertices.

By visiting the vertices and edges only a constant number of times, the algorithm achieves the required O(n + m) time complexity and O(n + m) auxiliary space complexity.
