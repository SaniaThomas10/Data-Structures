
import ods.Graph;
import ods.AdjacencyLists;

public class Main {

    static int testsPassed = 0;

    public static void main(String[] args) {

        System.out.println(
                "Exercise 12.7 - Strong Connectivity");

        System.out.println(
                "--------------------------------");

        // Test 1: Empty graph
        Graph g1 = new AdjacencyLists(0);

        test("Empty Graph", g1, true);

        // Test 2: Single vertex
        Graph g2 = new AdjacencyLists(1);

        test("Single Vertex", g2, true);

        // Test 3: Directed cycle
        Graph g3 = new AdjacencyLists(3);

        g3.addEdge(0, 1);
        g3.addEdge(1, 2);
        g3.addEdge(2, 0);

        test("Directed Cycle", g3, true);

        // Test 4: Directed path
        Graph g4 = new AdjacencyLists(3);

        g4.addEdge(0, 1);
        g4.addEdge(1, 2);

        test("Directed Path", g4, false);

        // Test 5: Disconnected graph
        Graph g5 = new AdjacencyLists(4);

        g5.addEdge(0, 1);
        g5.addEdge(1, 0);

        g5.addEdge(2, 3);
        g5.addEdge(3, 2);

        test("Disconnected Graph", g5, false);

        // Test 6: Two cycles connected one way
        Graph g6 = new AdjacencyLists(6);

        g6.addEdge(0, 1);
        g6.addEdge(1, 2);
        g6.addEdge(2, 0);

        g6.addEdge(3, 4);
        g6.addEdge(4, 5);
        g6.addEdge(5, 3);

        g6.addEdge(2, 3);

        test("Two Connected Cycles", g6, false);

        // Test 7: Add a return edge
        g6.addEdge(5, 0);

        test("Two Strongly Connected Cycles",
                g6, true);

        // Test 8: Isolated vertex
        Graph g8 = new AdjacencyLists(4);

        g8.addEdge(0, 1);
        g8.addEdge(1, 2);
        g8.addEdge(2, 0);

        test("Isolated Vertex", g8, false);

        // Large graph tests
        int[] sizes = {
                10000,
                20000,
                40000,
                80000,
                160000
        };

        System.out.println("\nLarge Graph Tests");

        System.out.println(
                "--------------------------------");

        for (int n : sizes) {

            Graph g = new AdjacencyLists(n);

            // Create a directed cycle
            for (int i = 0; i < n; i++) {

                g.addEdge(i, (i + 1) % n);
            }

            test("Cycle N = " + n, g, true);

            // Remove an edge to break the cycle
            g.removeEdge(n - 1, 0);

            test("Path N = " + n, g, false);
        }

        System.out.println(
                "\n--------------------------------");

        System.out.println(
                "Total tests passed: " + testsPassed);

        System.out.println("All tests passed.");
    }

    public static void test(
            String name, Graph g, boolean expected) {

        // Measure execution time
        long start = System.nanoTime();

        boolean actual =
                StrongConnectivity.isStronglyConnected(g);

        long end = System.nanoTime();

        double milliseconds =
                (end - start) / 1000000.0;

        // Count the number of directed edges
        int edges = 0;

        for (int i = 0; i < g.nVertices(); i++) {
            edges += g.outDegree(i);
        }

        boolean passed = actual == expected;

        // Display test results
        System.out.println("\nTest: " + name);

        System.out.println(
                "Vertices: " + g.nVertices());

        System.out.println("Edges: " + edges);

        System.out.println("Expected: " + expected);

        System.out.println("Actual: " + actual);

        System.out.printf(
                "Time: %.4f ms%n", milliseconds);

        System.out.println(
                "Result: " +
                (passed ? "Passed" : "Failed"));

        if (!passed) {

            throw new AssertionError(
                    "Test failed: " + name);
        }

        testsPassed++;
    }
}
