
import ods.DLList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ListIterator;
import java.util.Random;

public class Main {

    static int testsPassed = 0;

    public static void main(String[] args) {

        System.out.println(
                "Exercise 11.2 - DLList Merge-Sort");

        System.out.println(
                "--------------------------------");

        // Basic tests
        test("Empty List",
                new int[]{});

        test("Single Element",
                new int[]{5});

        test("Example List",
                new int[]{1, 7, 4, 6, 2, 8, 3, 5});

        test("Already Sorted",
                new int[]{1, 2, 3, 4, 5});

        test("Reverse Sorted",
                new int[]{5, 4, 3, 2, 1});

        test("Duplicate Elements",
                new int[]{4, 2, 4, 1, 2, 3});

        test("Negative Numbers",
                new int[]{-5, 3, -2, 0, 1});

        // Large input tests
        int[] sizes = {
                10000,
                20000,
                40000,
                80000,
                160000
        };

        Random random = new Random(42);

        System.out.println("\nLarge Input Tests");

        System.out.println(
                "--------------------------------");

        for (int n : sizes) {

            int[] values = new int[n];

            for (int i = 0; i < n; i++) {

                values[i] = random.nextInt(1000000);
            }

            test("N = " + n, values);
        }

        System.out.println(
                "\n--------------------------------");

        System.out.println(
                "Total tests passed: " + testsPassed);

        System.out.println("All tests passed.");
    }

    public static void test(
            String name, int[] values) {

        DLList<Integer> list = new DLList<>();

        // Insert values into the linked list
        for (int value : values) {
            list.add(value);
        }

        // Generate expected results
        // Arrays are used only for testing
        int[] expected = values.clone();

        Arrays.sort(expected);

        System.out.println("\nTest: " + name);

        if (values.length <= 20) {

            System.out.println(
                    "Original: " +
                    Arrays.toString(values));
        }

        // Measure merge-sort execution time
        long start = System.nanoTime();

        list.sort(Comparator.naturalOrder());

        long end = System.nanoTime();

        // Verify that the list size is unchanged
        boolean passed =
                list.size() == expected.length;

        // Verify the sorted order and both
        // directions of the linked list
        if (passed) {

            ListIterator<Integer> iterator =
                    list.listIterator(0);

            // Verify forward references
            for (int value : expected) {

                if (!iterator.hasNext() ||
                        iterator.next() != value) {

                    passed = false;
                    break;
                }
            }

            if (iterator.hasNext()) {
                passed = false;
            }

            // Verify backward references
            if (passed) {

                for (int i = expected.length - 1;
                        i >= 0; i--) {

                    if (!iterator.hasPrevious() ||
                            iterator.previous()
                            != expected[i]) {

                        passed = false;
                        break;
                    }
                }

                if (iterator.hasPrevious()) {
                    passed = false;
                }
            }
        }

        // Display smaller lists
        if (values.length <= 20) {

            System.out.print("Sorted: [");

            for (int i = 0; i < list.size(); i++) {

                if (i > 0) {
                    System.out.print(", ");
                }

                System.out.print(list.get(i));
            }

            System.out.println("]");
        }

        // Convert nanoseconds to milliseconds
        double milliseconds =
                (end - start) / 1000000.0;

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
