import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;

public class Main {

    static int testsPassed = 0;

    public static void main(String[] args) {

        System.out.println(
                "Exercise 13.4 - Modified XFastTrie");

        System.out.println("--------------------------------");

        ModifiedXFastTrie trie = new ModifiedXFastTrie();

        testFind("Empty Trie", trie, 10, null);

        check("Add 10", trie.add(10), true);
        check("Add 20", trie.add(20), true);
        check("Add 43", trie.add(43), true);
        check("Add 60", trie.add(60), true);
        check("Add 85", trie.add(85), true);

        check("Duplicate 43", trie.add(43), false);

        // Exact matches

        testFind("Exact Match 10", trie, 10, 10L);
        testFind("Exact Match 43", trie, 43, 43L);

        // Different successor distances

        testFind("Distance 1", trie, 42, 43L);
        testFind("Distance 3", trie, 40, 43L);
        testFind("Distance 20", trie, 23, 43L);
        testFind("Distance 24", trie, 61, 85L);

        testFind("Below Minimum", trie, 0, 10L);
        testFind("Above Maximum", trie, 90, null);

        // Removal tests

        check("Remove 43", trie.remove(43), true);

        testFind("Find 43 After Removal",
                trie, 43, 60L);

        check("Remove Missing 43",
                trie.remove(43), false);

        check("Size", trie.size(), 4);

        // Binary boundary tests

        ModifiedXFastTrie boundary =
                new ModifiedXFastTrie();

        check("Add 128", boundary.add(128), true);

        testFind("Boundary 127 to 128",
                boundary, 127, 128L);

        check("Add 256", boundary.add(256), true);

        testFind("Boundary 255 to 256",
                boundary, 255, 256L);

        check("Add 65536", boundary.add(65536), true);

        testFind("Boundary 65535 to 65536",
                boundary, 65535, 65536L);

        // Unsigned integer boundary tests

        check("Add Minimum",
                boundary.add(0), true);

        check("Add Maximum",
                boundary.add(4294967295L), true);

        testFind("Find Minimum",
                boundary, 0, 0L);

        testFind("Find Maximum",
                boundary, 4294967295L, 4294967295L);

        testFind("Near Maximum",
                boundary, 4294967294L, 4294967295L);

        // Large input tests

        int[] sizes = {
            10000,
            20000,
            40000,
            80000,
            160000
        };

        System.out.println("\nLarge Tests");
        System.out.println("--------------------------------");

        for (int n : sizes) {
            largeTest(n);
        }

        System.out.println("\n--------------------------------");

        System.out.println("Total tests passed: "
                + testsPassed);

        System.out.println("All tests passed.");
    }

    static void check(String name,
                      Object actual,
                      Object expected) {

        boolean passed = Objects.equals(actual, expected);

        System.out.println("\nTest: " + name);

        System.out.println("Expected: " + expected);

        System.out.println("Actual: " + actual);

        System.out.println("Result: "
                + (passed ? "Passed" : "Failed"));

        if (!passed) {

            throw new AssertionError(
                    "Test failed: " + name);
        }

        testsPassed++;
    }

    static void testFind(String name,
                         ModifiedXFastTrie trie,
                         long x,
                         Long expected) {

        Long original = trie.find(x);

        Long log = trie.findLog(x);

        Long logLog = trie.findLogLog(x);

        boolean passed =
                Objects.equals(original, expected)
                && Objects.equals(log, expected)
                && Objects.equals(logLog, expected);

        System.out.println("\nTest: " + name);

        System.out.println("Search Value: " + x);

        System.out.println("Expected: " + expected);

        System.out.println("Original Find: " + original);

        System.out.println("Log Find: " + log);

        System.out.println("LogLog Find: " + logLog);

        long distance = expected == null
                ? (1L << 32) : expected - x;

        System.out.println("Distance: " + distance);

        System.out.println("Result: "
                + (passed ? "Passed" : "Failed"));

        if (!passed) {

            throw new AssertionError(
                    "Test failed: " + name);
        }

        testsPassed++;
    }

    static void largeTest(int n) {

        ModifiedXFastTrie trie =
                new ModifiedXFastTrie();

        TreeSet<Long> reference = new TreeSet<>();

        Random random = new Random(42);

        long[] values = new long[n];

        long[] queries = new long[n];

        Long[] expected = new Long[n];

        for (int i = 0; i < n; i++) {

            values[i] =
                    Integer.toUnsignedLong(random.nextInt());

            boolean actual = trie.add(values[i]);

            boolean correct = reference.add(values[i]);

            if (actual != correct) {

                throw new AssertionError(
                        "Insertion failed");
            }
        }

        int uniqueValues = trie.size();

        // Generate the same queries for all methods.

        for (int i = 0; i < n; i++) {

            if (i % 3 == 0) {

                // Exact match
                queries[i] = values[i];

            } else if (i % 3 == 1) {

                // Search close to a stored value
                queries[i] = Math.max(0, values[i] - 1);

            } else {

                // Random search
                queries[i] =
                        Integer.toUnsignedLong(
                                random.nextInt());
            }

            expected[i] = reference.ceiling(queries[i]);
        }

        // Original find

        long start = System.nanoTime();

        for (int i = 0; i < n; i++) {

            Long actual = trie.find(queries[i]);

            if (!Objects.equals(actual, expected[i])) {

                throw new AssertionError(
                        "Original find failed");
            }
        }

        long end = System.nanoTime();

        double originalTime =
                (end - start) / 1000000.0;

        // Part 1

        start = System.nanoTime();

        for (int i = 0; i < n; i++) {

            Long actual = trie.findLog(queries[i]);

            if (!Objects.equals(actual, expected[i])) {

                throw new AssertionError(
                        "Log find failed");
            }
        }

        end = System.nanoTime();

        double logTime =
                (end - start) / 1000000.0;

        // Part 2

        start = System.nanoTime();

        for (int i = 0; i < n; i++) {

            Long actual = trie.findLogLog(queries[i]);

            if (!Objects.equals(actual, expected[i])) {

                throw new AssertionError(
                        "LogLog find failed");
            }
        }

        end = System.nanoTime();

        double logLogTime =
                (end - start) / 1000000.0;

        // Verify removal

        for (long x : values) {

            boolean actual = trie.remove(x);

            boolean correct = reference.remove(x);

            if (actual != correct) {

                throw new AssertionError(
                        "Removal failed");
            }
        }

        if (trie.size() != 0
                || trie.find(0) != null
                || trie.findLog(0) != null
                || trie.findLogLog(0) != null) {

            throw new AssertionError(
                    "Trie should be empty");
        }

        System.out.println("\nN = " + n);

        System.out.println("Unique Values: "
                + uniqueValues);

        System.out.printf(
                "Original Find Time: %.4f ms%n",
                originalTime);

        System.out.printf(
                "Log Find Time: %.4f ms%n",
                logTime);

        System.out.printf(
                "LogLog Find Time: %.4f ms%n",
                logLogTime);

        System.out.println("Final Size: "
                + trie.size());

        System.out.println("Result: Passed");

        testsPassed++;
    }
}