
import ods.MergeRedBlackTree;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {

    static int passed = 0;

    public static void main(String[] args) {

        System.out.println("Exercise 9.10");
        System.out.println("Red-Black Tree Merge Testing");
        System.out.println("----------------------------");

        int[] sizes = {
            0,
            1,
            3,
            10,
            1000,
            10000,
            20000,
            40000,
            80000,
            160000
        };

        for (int n : sizes) {
            test(n, n, null);
        }

        System.out.println();
        System.out.println("Randomized Testing");
        System.out.println("------------------");

        Random random = new Random(42);

        int before = passed;

        for (int i = 0; i < 10000; i++) {

            int n = random.nextInt(100);
            int m = random.nextInt(100);

            test(n, m, random);
        }

        System.out.println(
                "Randomized merges passed: "
                + (passed - before));

        System.out.println();

        System.out.println(
                "Total tests passed: " + passed);
    }

    static void test(int n, int m, Random random) {

        MergeRedBlackTree t1 = new MergeRedBlackTree();
        MergeRedBlackTree t2 = new MergeRedBlackTree(t1);

        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second = new ArrayList<>();

        // Create the keys for T1
        for (int i = 0; i < n; i++) {
            first.add(i);
        }

        // Create the keys for T2
        for (int i = 0; i < m; i++) {
            second.add(n + i);
        }

        // Randomize the insertion order
        if (random != null) {

            Collections.shuffle(first, random);
            Collections.shuffle(second, random);
        }

        // Build T1
        for (int x : first) {
            t1.add(x);
        }

        // Build T2
        for (int x : second) {
            t2.add(x);
        }

        // Only merge trees with equal black heights
        if (t1.blackHeight() != t2.blackHeight()) {

            if (random == null) {
                throw new AssertionError(
                        "Unexpected black-height mismatch");
            }

            return;
        }

        int h = t1.blackHeight();

        // Measure the merge operation
        long start = System.nanoTime();

        t1.merge(t2);

        long end = System.nanoTime();

        double time = (end - start) / 1000000.0;

        // Verify the red-black tree properties
        t1.check();
        t2.check();

        // Verify the size of the merged tree
        if (t1.size() != n + m || t2.size() != 0) {

            throw new AssertionError("Incorrect tree size");
        }

        // Verify every key and its order
        int i = 0;

        for (int x : t1) {

            if (x != i) {

                throw new AssertionError(
                        "Incorrect key order");
            }

            i++;
        }

        // Make sure no keys are missing
        if (i != n + m) {

            throw new AssertionError("Missing keys");
        }

        passed++;

        // Print the regular test results
        if (random == null) {

            System.out.printf(
                    "N = %d per tree | "
                    + "Black height = %d | "
                    + "Merged size = %d | "
                    + "Time = %.6f ms | Passed%n",
                    n, h, t1.size(), time);
        }
    }
}
