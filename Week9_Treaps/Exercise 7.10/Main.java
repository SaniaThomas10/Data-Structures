import ods.Treap;
import java.util.Random;
import java.util.TreeSet;
import java.util.ArrayList;

public class Main {

    static int passed = 0;
    static int failed = 0;

    public static void check(
            String name, boolean condition) {

        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static boolean checkRanks(
            Treap<Integer> treap,
            TreeSet<Integer> expected) {

        if (treap.size() != expected.size()) {
            return false;
        }

        int i = 0;

        for (int value : expected) {
            if (!treap.get(i).equals(value)) {
                return false;
            }

            i++;
        }

        return true;
    }

    public static boolean invalidRank(
            Treap<Integer> treap, int i) {

        try {
            treap.get(i);
            return false;
        } catch (IndexOutOfBoundsException e) {
            return true;
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Exercise 7.10 - Treap Rank Search");

        System.out.println("\nIndividual Tests");

        Treap<Integer> treap = new Treap<>();
        TreeSet<Integer> expected = new TreeSet<>();

        check("Empty Treap", treap.size() == 0);

        check("Get from empty Treap",
                invalidRank(treap, 0));

        int[] values = {
                40, 20, 60, 10, 30, 50, 70
        };

        for (int value : values) {
            treap.add(value);
            expected.add(value);
        }

        check("Size after insertion",
                treap.size() == 7);

        check("get(0) = 10", treap.get(0) == 10);
        check("get(1) = 20", treap.get(1) == 20);
        check("get(2) = 30", treap.get(2) == 30);
        check("get(3) = 40", treap.get(3) == 40);
        check("get(4) = 50", treap.get(4) == 50);
        check("get(5) = 60", treap.get(5) == 60);
        check("get(6) = 70", treap.get(6) == 70);

        check("All ranks after insertion",
                checkRanks(treap, expected));

        check("Negative rank",
                invalidRank(treap, -1));

        check("Rank equal to size",
                invalidRank(treap, 7));

        check("Duplicate insertion",
                !treap.add(40));

        check("Ranks after duplicate insertion",
                checkRanks(treap, expected));

        check("Remove 40", treap.remove(40));
        expected.remove(40);

        check("Ranks after removing 40",
                checkRanks(treap, expected));

        check("Remove smallest key",
                treap.remove(10));

        expected.remove(10);

        check("Ranks after removing smallest",
                checkRanks(treap, expected));

        check("Remove largest key",
                treap.remove(70));

        expected.remove(70);

        check("Ranks after removing largest",
                checkRanks(treap, expected));

        check("Remove missing key",
                !treap.remove(999));

        treap.add(-20);
        expected.add(-20);

        treap.add(-10);
        expected.add(-10);

        check("Ranks with negative keys",
                checkRanks(treap, expected));

        check("Smallest negative key",
                treap.get(0) == -20);

        for (int value : expected) {
            treap.remove(value);
        }

        check("Empty after all removals",
                treap.size() == 0);

        check("Invalid rank after all removals",
                invalidRank(treap, 0));

        System.out.println("\nLarge Input Tests");

        System.out.printf(
                "%-10s %-10s %-12s %-12s %-12s%n",
                "N", "Unique", "Add(ms)",
                "Get(ms)", "Remove(ms)");

        int[] sizes = {
                10000, 20000, 40000, 80000, 160000
        };

        for (int n : sizes) {

            Treap<Integer> testTreap = new Treap<>();
            TreeSet<Integer> reference = new TreeSet<>();

            Random random = new Random(42);

            int[] input = new int[n];

            for (int i = 0; i < n; i++) {
                input[i] = random.nextInt();
            }

            boolean correct = true;

            long start = System.nanoTime();

            for (int value : input) {

                boolean actual = testTreap.add(value);
                boolean wanted = reference.add(value);

                if (actual != wanted) {
                    correct = false;
                }
            }

            double addTime =
                    (System.nanoTime() - start)
                            / 1_000_000.0;

            int unique = reference.size();

            ArrayList<Integer> sorted =
                    new ArrayList<>(reference);

            start = System.nanoTime();

            for (int i = 0; i < sorted.size(); i++) {

                if (!testTreap.get(i)
                        .equals(sorted.get(i))) {

                    correct = false;
                }
            }

            double getTime =
                    (System.nanoTime() - start)
                            / 1_000_000.0;

            start = System.nanoTime();

            for (int value : input) {

                boolean actual = testTreap.remove(value);
                boolean wanted = reference.remove(value);

                if (actual != wanted) {
                    correct = false;
                }

                // Check boundary ranks after removal
                if (!reference.isEmpty()) {

                    if (!testTreap.get(0)
                            .equals(reference.first())) {

                        correct = false;
                    }

                    if (!testTreap.get(
                            reference.size() - 1)
                            .equals(reference.last())) {

                        correct = false;
                    }
                }
            }

            double removeTime =
                    (System.nanoTime() - start)
                            / 1_000_000.0;

            if (testTreap.size() != 0) {
                correct = false;
            }

            System.out.printf(
                    "%-10d %-10d %-12.4f %-12.4f %-12.4f%n",
                    n, unique, addTime,
                    getTime, removeTime);

            check("Large test N = " + n, correct);
        }

        System.out.println("\nTest Summary");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}