
import ods.*;
import java.util.*;
import java.io.*;

public class Main {

    static final String[] names = {
        "SkiplistSSet",
        "ScapegoatTree",
        "Treap",
        "RedBlackTree"
    };

    // Add order, find order, remove order
    static final String[][] scenarios = {
        {"Random", "Random", "Random"},
        {"Sorted", "Sorted", "Sorted"},
        {"Sorted", "Random", "Random"},
        {"Random", "Sorted", "Sorted"},
        {"Reverse", "Random", "Reverse"},
        {"Sorted", "Random", "Reverse"}
    };

    static final int REPEATS = 3;

    // Create the selected SSet implementation
    static SSet<Integer> create(int type) {

        switch (type) {

            case 0:
                return new SkiplistSSet<Integer>();

            case 1:
                return new ScapegoatTree<Integer>();

            case 2:
                return new Treap<Integer>();

            case 3:
                return new RedBlackTree<Integer>();

            default:
                throw new IllegalArgumentException();
        }
    }

    // Generate data in the requested order
    static Integer[] order(int n, String kind, long seed) {

        Integer[] a = new Integer[n];

        for (int i = 0; i < n; i++) {
            a[i] = i;
        }

        if (kind.equals("Random")) {

            Collections.shuffle(
                    Arrays.asList(a),
                    new Random(seed)
            );
        }

        if (kind.equals("Reverse")) {
            Collections.reverse(Arrays.asList(a));
        }

        return a;
    }

    // Test add, find, and remove
    static double[] run(
            int type,
            Integer[] add,
            Integer[] find,
            Integer[] remove) {

        SSet<Integer> s = create(type);

        // Test add(x)
        long start = System.nanoTime();

        for (Integer x : add) {

            if (!s.add(x)) {
                throw new AssertionError("Add failed");
            }
        }

        long a = System.nanoTime();

        if (s.size() != add.length) {
            throw new AssertionError("Wrong size");
        }

        // Test find(x)
        long f0 = System.nanoTime();

        for (Integer x : find) {

            if (!x.equals(s.find(x))) {
                throw new AssertionError("Find failed");
            }
        }

        long f = System.nanoTime();

        // Test remove(x)
        for (Integer x : remove) {

            if (!s.remove(x)) {
                throw new AssertionError("Remove failed");
            }
        }

        long r = System.nanoTime();

        // Verify that every element was removed
        if (s.size() != 0) {
            throw new AssertionError("Not empty");
        }

        // Convert nanoseconds to milliseconds
        return new double[] {
            (a - start) / 1000000.0,
            (f - f0) / 1000000.0,
            (r - f) / 1000000.0
        };
    }

    public static void main(String[] args)
            throws IOException {

        int[] sizes = {
            10000,
            20000,
            40000,
            80000,
            160000
        };

        System.out.println("Exercise 9.14");
        System.out.println("SSet Performance Comparison");
        System.out.println("---------------------------");

        // Warm up the JVM before recording results
        System.out.println("Warming up...");

        for (int t = 0; t < 4; t++) {

            for (int j = 0; j < 3; j++) {

                run(
                    t,
                    order(5000, "Random", j),
                    order(5000, "Random", j + 1),
                    order(5000, "Random", j + 2)
                );
            }
        }

        int passed = 0;

        // Save the results to a CSV file
        try (PrintWriter out =
                     new PrintWriter("results.csv")) {

            out.println(
                "Scenario,Size,Implementation,"
                + "Add_ms,Find_ms,Remove_ms,Total_ms"
            );

            for (int n : sizes) {

                for (int sc = 0;
                     sc < scenarios.length; sc++) {

                    System.out.println();
                    System.out.println(
                        "Scenario " + (sc + 1)
                        + " | N = " + n
                    );

                    System.out.println(
                        "Add: " + scenarios[sc][0]
                        + " | Find: " + scenarios[sc][1]
                        + " | Remove: " + scenarios[sc][2]
                    );

                    double[][][] times =
                            new double[4][3][REPEATS];

                    // Repeat each experiment three times
                    for (int rep = 0;
                         rep < REPEATS; rep++) {

                        long seed = 42L + 100L * sc + rep;

                        Integer[] add = order(
                            n, scenarios[sc][0], seed
                        );

                        Integer[] find = order(
                            n, scenarios[sc][1], seed + 1000
                        );

                        Integer[] remove = order(
                            n, scenarios[sc][2], seed + 2000
                        );

                        // Rotate implementation order
                        for (int j = 0; j < 4; j++) {

                            int t = (j + rep) % 4;

                            double[] v = run(
                                t, add, find, remove
                            );

                            for (int k = 0; k < 3; k++) {
                                times[t][k][rep] = v[k];
                            }

                            passed++;
                        }
                    }

                    // Calculate median execution times
                    for (int t = 0; t < 4; t++) {

                        for (int k = 0; k < 3; k++) {
                            Arrays.sort(times[t][k]);
                        }

                        double a = times[t][0][1];
                        double f = times[t][1][1];
                        double r = times[t][2][1];

                        double total = a + f + r;

                        // Save results to CSV
                        String line = String.format(
                            Locale.US,
                            "%d,%d,%s,%.6f,%.6f,%.6f,%.6f",
                            sc + 1,
                            n,
                            names[t],
                            a,
                            f,
                            r,
                            total
                        );

                        out.println(line);

                        // Display results in the terminal
                        System.out.printf(
                            "%-16s | Add: %10.6f ms"
                            + " | Find: %10.6f ms"
                            + " | Remove: %10.6f ms"
                            + " | Total: %10.6f ms%n",
                            names[t],
                            a,
                            f,
                            r,
                            total
                        );
                    }
                }
            }
        }

        System.out.println();
        System.out.println("---------------------------");
        System.out.println(
            "Benchmark runs passed: " + passed
        );

        System.out.println(
            "Results saved to results.csv"
        );
    }
}
