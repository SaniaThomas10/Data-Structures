
## Exercise 12.6 - Spanning Forest

### Problem

Let G be an undirected graph. A spanning forest of G is a collection of trees, one per connected component, whose edges belong to G and whose vertices contain all vertices of G.

Show how to compute a spanning forest of G in O(n + m) time.

### Solution

To compute a spanning forest, I would use Depth-First Search (DFS) with an adjacency list representation of the graph.

First, I would create a visited array to keep track of which vertices have already been visited. I would also create an empty forest containing all the vertices of the original graph.

I would then iterate through every vertex in the graph. Whenever I encounter an unvisited vertex, I would start a new DFS from that vertex.

During DFS, whenever an unvisited neighboring vertex is discovered, I would add the edge connecting the current vertex to that neighbor to the spanning forest.

Once DFS finishes exploring a connected component, I would continue searching for unvisited vertices and repeat the process.

Each DFS traversal creates one spanning tree for its connected component. Isolated vertices are included as individual trees with no edges.

### Pseudocode

```text
spanningForest(G):

    visited = array of n false values
    forest = graph with n vertices and no edges

    for each vertex u in G:

        if visited[u] == false:

            DFS(G, u, visited, forest)

    return forest


DFS(G, u, visited, forest):

    visited[u] = true

    for each neighbor v of u:

        if visited[v] == false:

            forest.addEdge(u, v)

            DFS(G, v, visited, forest)
```

### Example

Original undirected graph:

```text
    0 ----- 1          4 ----- 5
    |       |           \     /
    |       |            \   /
    2 ----- 3              6

    7
```

One possible spanning forest:

```text
    0 ----- 1          4 ----- 5
            |                 |
            |                 |
    2 ----- 3                 6

    7
```

The original graph contains:

- 8 vertices
- 7 undirected edges
- 3 connected components

The resulting spanning forest contains:

- 8 vertices
- 5 undirected edges
- 3 spanning trees

If a graph contains n vertices and k connected components, its spanning forest contains exactly n - k edges.

### Why the Algorithm Works

DFS visits every vertex within a connected component.

An edge is only added to the spanning forest when an unvisited vertex is discovered. This prevents cycles from forming.

Starting a new DFS whenever an unvisited vertex is encountered ensures that every connected component is included.

Therefore, the resulting forest contains all vertices of the original graph and exactly one spanning tree for each connected component.

### Complexity Analysis

Let:

- n = number of vertices
- m = number of undirected edges

Initializing the visited array takes O(n) time.

Iterating through all vertices takes O(n) time.

During DFS, each vertex is visited exactly once. Each undirected edge is examined twice because it appears in the adjacency lists of both endpoints.

Examining all edges therefore takes O(2m), which simplifies to O(m).

The total time complexity is:

    O(n) + O(n) + O(m)

    = O(n + m)

### Space Complexity

The visited array requires O(n) space.

The recursive DFS call stack requires O(n) space in the worst case.

The resulting spanning forest requires O(n) space because it contains n vertices and n - k edges.

| Operation | Complexity |
|-----------|------------|
| Initialize visited array | O(n) |
| Iterate through vertices | O(n) |
| Examine all edges | O(m) |
| Total time complexity | O(n + m) |
| Auxiliary space complexity | O(n) |

### Conclusion

By performing DFS from every unvisited vertex and recording only the edges that discover new vertices, I can compute a spanning forest in O(n + m) time.

This algorithm works for both connected and disconnected undirected graphs.
