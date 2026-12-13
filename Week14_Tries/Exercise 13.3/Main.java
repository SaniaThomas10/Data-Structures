import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;

public class Main {

    static int testsPassed = 0;

    public static void main(String[] args) {

        System.out.println("Exercise 13.3 - String Trie");
        System.out.println("--------------------------------");

        StringTrie trie = new StringTrie();

        check("Empty Trie", trie.find("apple"), null);

        // Insertion tests

        check("Add apple", trie.add("apple"), true);
        check("Add app", trie.add("app"), true);
        check("Add banana", trie.add("banana"), true);
        check("Add car", trie.add("car"), true);
        check("Add care", trie.add("care"), true);
        check("Add cat", trie.add("cat"), true);
        check("Add dog", trie.add("dog"), true);

        check("Duplicate apple", trie.add("apple"), false);

        // Exact search tests

        check("Find apple", trie.find("apple"), "apple");
        check("Find app", trie.find("app"), "app");
        check("Find banana", trie.find("banana"), "banana");
        check("Find car", trie.find("car"), "car");
        check("Find care", trie.find("care"), "care");
        check("Find cat", trie.find("cat"), "cat");
        check("Find dog", trie.find("dog"), "dog");

        // Successor search tests

        check("Find a", trie.find("a"), "app");
        check("Find appl", trie.find("appl"), "apple");
        check("Find b", trie.find("b"), "banana");
        check("Find cab", trie.find("cab"), "car");
        check("Find card", trie.find("card"), "care");
        check("Find cas", trie.find("cas"), "cat");
        check("Find cow", trie.find("cow"), "dog");
        check("Find zebra", trie.find("zebra"), null);

        // Removal tests

        check("Remove car", trie.remove("car"), true);

        check("Find car After Removal",
                trie.find("car"), "care");

        check("Find care After Removal",
                trie.find("care"), "care");

        check("Remove Missing car",
                trie.remove("car"), false);

        check("Remove app", trie.remove("app"), true);

        check("Find app After Removal",
                trie.find("app"), "apple");

        check("Size", trie.size(), 5);

        // Empty string tests

        check("Add Empty String", trie.add(""), true);

        check("Find Empty String", trie.find(""), "");

        check("Remove Empty String", trie.remove(""), true);

        check("Find Empty String After Removal",
                trie.find(""), "apple");

        // Case sensitivity tests

        check("Add Apple", trie.add("Apple"), true);

        check("Find Apple", trie.find("Apple"), "Apple");

        check("Find Lowercase apple",
                trie.find("apple"), "apple");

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
            throw new AssertionError("Test failed: " + name);
        }

        testsPassed++;
    }

    static String randomString(Random random) {

        int length = 1 + random.nextInt(12);

        StringBuilder s = new StringBuilder();

        for (int i = 0; i < length; i++) {

            char c = (char) ('a' + random.nextInt(26));

            s.append(c);
        }

        return s.toString();
    }

    static void largeTest(int n) {

        StringTrie trie = new StringTrie();

        TreeSet<String> reference = new TreeSet<>();

        Random random = new Random(42);

        String[] values = new String[n];

        for (int i = 0; i < n; i++) {
            values[i] = randomString(random);
        }

        // Insertion test

        long start = System.nanoTime();

        for (String s : values) {

            boolean actual = trie.add(s);
            boolean expected = reference.add(s);

            if (actual != expected) {
                throw new AssertionError(
                        "Insertion failed for " + s);
            }
        }

        long end = System.nanoTime();

        double addTime = (end - start) / 1000000.0;

        int uniqueStrings = trie.size();

        // Search test

        start = System.nanoTime();

        for (int i = 0; i < n; i++) {

            String s = randomString(random);

            String actual = trie.find(s);

            String expected = reference.ceiling(s);

            if (!Objects.equals(actual, expected)) {

                throw new AssertionError(
                        "Find failed for " + s
                        + ", expected: " + expected
                        + ", actual: " + actual);
            }
        }

        end = System.nanoTime();

        double findTime = (end - start) / 1000000.0;

        // Removal test

        start = System.nanoTime();

        for (String s : values) {

            boolean actual = trie.remove(s);
            boolean expected = reference.remove(s);

            if (actual != expected) {
                throw new AssertionError(
                        "Removal failed for " + s);
            }
        }

        end = System.nanoTime();

        double removeTime = (end - start) / 1000000.0;

        if (trie.size() != 0 || trie.find("") != null) {
            throw new AssertionError("Trie should be empty");
        }

        System.out.println("\nN = " + n);

        System.out.println("Unique Strings: "
                + uniqueStrings);

        System.out.printf("Add Time: %.4f ms%n", addTime);

        System.out.printf("Find Time: %.4f ms%n", findTime);

        System.out.printf("Remove Time: %.4f ms%n",
                removeTime);

        System.out.println("Final Size: " + trie.size());

        System.out.println("Result: Passed");

        testsPassed++;
    }
}