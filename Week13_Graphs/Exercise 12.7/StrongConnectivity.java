
import ods.Graph;
import ods.AdjacencyLists;

import java.util.ArrayDeque;
import java.util.Queue;

public class StrongConnectivity {

    // Exercise 12.7
    public static boolean isStronglyConnected(Graph g) {

        int n = g.nVertices();

        // Empty and single-vertex graphs
        if (n <= 1) {
            return true;
        }

        // First BFS on the original graph
        if (!bfs(g, 0)) {
            return false;
        }

        // Create the transpose graph
        Graph reversed = new AdjacencyLists(n);

        // Reverse every edge
        for (int i = 0; i < n; i++) {

            for (int j : g.outEdges(i)) {

                reversed.addEdge(j, i);
            }
        }

        // Second BFS on the reversed graph
        return bfs(reversed, 0);
    }

    // Returns true if every vertex is reachable
    private static boolean bfs(Graph g, int r) {

        int n = g.nVertices();

        boolean[] visited = new boolean[n];

        Queue<Integer> q = new ArrayDeque<>();

        visited[r] = true;

        q.add(r);

        int count = 1;

        while (!q.isEmpty()) {

            int u = q.remove();

            for (int v : g.outEdges(u)) {

                if (!visited[v]) {

                    visited[v] = true;

                    q.add(v);

                    count++;
                }
            }
        }

        return count == n;
    }
}
