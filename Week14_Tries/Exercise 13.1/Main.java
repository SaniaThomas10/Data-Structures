
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;

public class Main {

    static int testsPassed = 0;

    public static void main(String[] args) {

        System.out.println(
                "Exercise 13.1 - Simplified BinaryTrie");

        System.out.println(
                "--------------------------------");

        SimplifiedBinaryTrie trie =
                new SimplifiedBinaryTrie();

        // Empty trie
        check("Empty Trie", trie.find(5), null);

        // Insert values
        check("Add 2", trie.add(2), true);
        check("Add 5", trie.add(5), true);
        check("Add 7", trie.add(7), true);

        // Duplicate insertion
        check("Duplicate 5", trie.add(5), false);

        // Exact matches
        check("Find 2", trie.find(2), 2);
        check("Find 5", trie.find(5), 5);
        check("Find 7", trie.find(7), 7);

        // Successor searches
        check("Find 0", trie.find(0), 2);
        check("Find 3", trie.find(3), 5);
        check("Find 4", trie.find(4), 5);
        check("Find 6", trie.find(6), 7);
        check("Find 8", trie.find(8), null);

        // Removal
        check("Remove 5", trie.remove(5), true);
        check("Find 5 After Removal", trie.find(5), 7);
        check("Remove Missing 5", trie.remove(5), false);
        check("Size", trie.size(), 2);

        // Negative integers
        check("Add -10", trie.add(-10), true);
        check("Add -3", trie.add(-3), true);
        check("Find -8", trie.find(-8), -3);
        check("Find -1", trie.find(-1), 2);

        // Integer boundaries
        check("Add Minimum Integer",
                trie.add(Integer.MIN_VALUE), true);

        check("Add Maximum Integer",
                trie.add(Integer.MAX_VALUE), true);

        check("Find Minimum Integer",
                trie.find(Integer.MIN_VALUE),
                Integer.MIN_VALUE);

        check("Find Maximum Integer",
                trie.find(Integer.MAX_VALUE),
                Integer.MAX_VALUE);

        // Large tests
        int[] sizes = {
                10000,
                20000,
                40000,
                80000,
                160000
        };

        System.out.println("\nLarge Tests");

        System.out.println(
                "--------------------------------");

        for (int n : sizes) {

            largeTest(n);
        }

        System.out.println(
                "\n--------------------------------");

        System.out.println(
                "Total tests passed: " + testsPassed);

        System.out.println("All tests passed.");
    }

    static void check(
            String name, Object actual, Object expected) {

        boolean passed = Objects.equals(actual, expected);

        System.out.println("\nTest: " + name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        System.out.println(
                "Result: " +
                (passed ? "Passed" : "Failed"));

        if (!passed) {

            throw new AssertionError(
                    "Test failed: " + name);
        }

        testsPassed++;
    }

    static void largeTest(int n) {

        SimplifiedBinaryTrie trie =
                new SimplifiedBinaryTrie();

        TreeSet<Integer> reference = new TreeSet<>();

        Random random = new Random(42);

        int[] values = new int[n];

        // Generate random values
        for (int i = 0; i < n; i++) {

            values[i] = random.nextInt();
        }

        // Test insertion
        long start = System.nanoTime();

        for (int x : values) {

            boolean actual = trie.add(x);
            boolean expected = reference.add(x);

            if (actual != expected) {

                throw new AssertionError(
                        "Insertion failed");
            }
        }

        long end = System.nanoTime();

        double addTime = (end - start) / 1000000.0;

        // Test searches
        start = System.nanoTime();

        for (int i = 0; i < n; i++) {

            int x = random.nextInt();

            Integer actual = trie.find(x);
            Integer expected = reference.ceiling(x);

            if (!Objects.equals(actual, expected)) {

                throw new AssertionError(
                        "Find failed for " + x);
            }
        }

        end = System.nanoTime();

        double findTime = (end - start) / 1000000.0;

        // Test removal
        start = System.nanoTime();

        for (int x : values) {

            boolean actual = trie.remove(x);
            boolean expected = reference.remove(x);

            if (actual != expected) {

                throw new AssertionError(
                        "Removal failed");
            }
        }

        end = System.nanoTime();

        double removeTime = (end - start) / 1000000.0;

        if (trie.size() != 0 || trie.find(0) != null) {

            throw new AssertionError(
                    "Trie should be empty");
        }

        System.out.println("\nN = " + n);

        System.out.printf(
                "Add Time: %.4f ms%n", addTime);

        System.out.printf(
                "Find Time: %.4f ms%n", findTime);

        System.out.printf(
                "Remove Time: %.4f ms%n", removeTime);

        System.out.println("Final Size: " + trie.size());

        System.out.println("Result: Passed");

        testsPassed++;
    }
}
