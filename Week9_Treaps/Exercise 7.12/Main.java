import ods.Treap;
import java.util.Random;
import java.util.TreeSet;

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

    public static Treap<Integer> createTreap(
            int... values) {

        Treap<Integer> treap = new Treap<>();

        for (int value : values) {
            treap.add(value);
        }

        return treap;
    }

    public static boolean checkValues(
            Treap<Integer> treap, int... expected) {

        if (treap.size() != expected.length) {
            return false;
        }

        for (int i = 0; i < expected.length; i++) {

            if (treap.get(i) != expected[i]) {
                return false;
            }
        }

        return true;
    }

    public static boolean checkRanks(
            Treap<Integer> treap,
            TreeSet<Integer> expected) {

        if (treap.size() != expected.size()) {
            return false;
        }

        int i = 0;

        for (int value : expected) {

            if (treap.get(i) != value) {
                return false;
            }

            i++;
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(
                "Exercise 7.12 - Treap Split");

        System.out.println("\nIndividual Tests");

        // Test 1: Normal split
        Treap<Integer> t = createTreap(
                10, 20, 30, 40, 50, 60, 70);

        Treap<Integer> t2 = t.split(40);

        check("Original Treap after split(40)",
                checkValues(t, 10, 20, 30, 40));

        check("Returned Treap after split(40)",
                checkValues(t2, 50, 60, 70));

        check("Original Treap size", t.size() == 4);

        check("Returned Treap size", t2.size() == 3);

        check("Split key stays in original Treap",
                t.get(3) == 40);

        // Test 2: Independent modifications
        check("Add to original Treap", t.add(25));

        check("Add to returned Treap", t2.add(80));

        check("Remove from original Treap",
                t.remove(20));

        check("Remove from returned Treap",
                t2.remove(60));

        check("Original Treap remains independent",
                checkValues(t, 10, 25, 30, 40));

        check("Returned Treap remains independent",
                checkValues(t2, 50, 70, 80));

        // Test 3: Split using a missing key
        t = createTreap(10, 20, 30, 40, 50);

        t2 = t.split(35);

        check("Missing split key - original",
                checkValues(t, 10, 20, 30));

        check("Missing split key - returned",
                checkValues(t2, 40, 50));

        // Test 4: Split below minimum
        t = createTreap(10, 20, 30);

        t2 = t.split(5);

        check("Split below minimum - original empty",
                t.size() == 0);

        check("Split below minimum - returned",
                checkValues(t2, 10, 20, 30));

        // Test 5: Split above maximum
        t = createTreap(10, 20, 30);

        t2 = t.split(100);

        check("Split above maximum - original",
                checkValues(t, 10, 20, 30));

        check("Split above maximum - returned empty",
                t2.size() == 0);

        // Test 6: Split at minimum
        t = createTreap(10, 20, 30);

        t2 = t.split(10);

        check("Split at minimum - original",
                checkValues(t, 10));

        check("Split at minimum - returned",
                checkValues(t2, 20, 30));

        // Test 7: Split at maximum
        t = createTreap(10, 20, 30);

        t2 = t.split(30);

        check("Split at maximum - original",
                checkValues(t, 10, 20, 30));

        check("Split at maximum - returned empty",
                t2.size() == 0);

        // Test 8: Empty Treap
        t = new Treap<>();

        t2 = t.split(10);

        check("Split empty Treap - original",
                t.size() == 0);

        check("Split empty Treap - returned",
                t2.size() == 0);

        // Test 9: Single element
        t = createTreap(10);

        t2 = t.split(10);

        check("Single element retained",
                checkValues(t, 10));

        check("Single element - returned empty",
                t2.size() == 0);

        t = createTreap(10);

        t2 = t.split(5);

        check("Single element moved - original empty",
                t.size() == 0);

        check("Single element moved - returned",
                checkValues(t2, 10));

        // Test 10: Negative keys
        t = createTreap(-30, -20, -10, 0, 10, 20);

        t2 = t.split(-10);

        check("Negative keys - original",
                checkValues(t, -30, -20, -10));

        check("Negative keys - returned",
                checkValues(t2, 0, 10, 20));

        // Test 11: Repeated splits
        t = createTreap(
                10, 20, 30, 40, 50, 60, 70);

        t2 = t.split(50);

        Treap<Integer> t3 = t.split(30);

        check("Repeated split - first Treap",
                checkValues(t, 10, 20, 30));

        check("Repeated split - second Treap",
                checkValues(t2, 60, 70));

        check("Repeated split - third Treap",
                checkValues(t3, 40, 50));

        // Large input tests
        System.out.println("\nLarge Input Tests");

        System.out.printf(
                "%-10s %-10s %-10s %-10s %-15s%n",
                "N", "Unique", "Left Size",
                "Right Size", "Split (ms)");

        int[] sizes = {
                10000, 20000, 40000, 80000, 160000
        };

        for (int n : sizes) {

            Treap<Integer> testTreap = new Treap<>();

            TreeSet<Integer> reference =
                    new TreeSet<>();

            Random random = new Random(42);

            boolean correct = true;

            for (int i = 0; i < n; i++) {

                int value = random.nextInt();

                boolean actual = testTreap.add(value);
                boolean wanted = reference.add(value);

                if (actual != wanted) {
                    correct = false;
                }
            }

            int unique = reference.size();

            int splitKey = 0;

            TreeSet<Integer> expectedLeft =
                    new TreeSet<>(
                            reference.headSet(
                                    splitKey, true));

            TreeSet<Integer> expectedRight =
                    new TreeSet<>(
                            reference.tailSet(
                                    splitKey, false));

            // Measure only the split operation
            long start = System.nanoTime();

            Treap<Integer> rightTreap =
                    testTreap.split(splitKey);

            double splitTime =
                    (System.nanoTime() - start)
                            / 1_000_000.0;

            // Verify every rank in both Treaps
            if (!checkRanks(
                    testTreap, expectedLeft)) {
                correct = false;
            }

            if (!checkRanks(
                    rightTreap, expectedRight)) {
                correct = false;
            }

            // Verify no keys were lost
            if (testTreap.size() + rightTreap.size()
                    != unique) {
                correct = false;
            }

            System.out.printf(
                    "%-10d %-10d %-10d %-10d %-15.6f%n",
                    n, unique, testTreap.size(),
                    rightTreap.size(), splitTime);

            // Verify both Treaps support removal
            for (int value : expectedLeft) {

                if (!testTreap.remove(value)) {
                    correct = false;
                }
            }

            for (int value : expectedRight) {

                if (!rightTreap.remove(value)) {
                    correct = false;
                }
            }

            if (testTreap.size() != 0
                    || rightTreap.size() != 0) {

                correct = false;
            }

            check("Large test N = " + n, correct);
        }

        System.out.println("\nTest Summary");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}