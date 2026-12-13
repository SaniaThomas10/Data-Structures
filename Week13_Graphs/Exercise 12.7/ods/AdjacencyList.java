
package ods;

import java.util.ArrayList;
import java.util.List;

public class AdjacencyLists implements Graph {

    int n;

    List<Integer>[] adj;

    @SuppressWarnings("unchecked")
    public AdjacencyLists(int n0) {

        n = n0;

        adj = (List<Integer>[]) new List[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<Integer>();
        }
    }

    public void addEdge(int i, int j) {
        adj[i].add(j);
    }

    public void removeEdge(int i, int j) {
        adj[i].remove(Integer.valueOf(j));
    }

    public boolean hasEdge(int i, int j) {
        return adj[i].contains(j);
    }

    public int nVertices() {
        return n;
    }

    public int outDegree(int i) {
        return adj[i].size();
    }

    public int inDegree(int i) {
        return inEdges(i).size();
    }

    public List<Integer> outEdges(int i) {
        return adj[i];
    }

    public List<Integer> inEdges(int i) {

        List<Integer> edges = new ArrayList<>();

        for (int j = 0; j < n; j++) {

            if (adj[j].contains(i)) {
                edges.add(j);
            }
        }

        return edges;
    }
}
