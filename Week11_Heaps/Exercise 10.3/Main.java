
import java.util.Comparator;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    static int passed = 0;
    static int failed = 0;

    public static void check(String name, boolean result) {
        if (result) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static BinaryHeap<Integer> createHeap(int... values) {
        BinaryHeap<Integer> heap =
            new BinaryHeap<Integer>(Comparator.naturalOrder());

        for (int value : values) {
            heap.add(value);
        }

        return heap;
    }

    public static void individualTests() {

        System.out.println("================================");
        System.out.println("Exercise 10.3 - Binary Heap");
        System.out.println("================================");

        // Test 1: Remove the root
        System.out.println("\nTest 1: Remove Root");

        BinaryHeap<Integer> heap =
            createHeap(2, 5, 7, 10, 12, 9, 8);

        System.out.print("Original heap: ");
        heap.printHeap();

        int removed = heap.remove(0);

        System.out.println("Removed: " + removed);
        System.out.print("Updated heap: ");
        heap.printHeap();

        check("Correct root removed", removed == 2);
        check("Valid heap", heap.isValidHeap());
        check("Correct size", heap.size() == 6);
        check("New minimum is 5", heap.peek() == 5);

        // Test 2: Remove a middle element
        System.out.println("\nTest 2: Remove Middle Element");

        heap = createHeap(2, 5, 7, 10, 12, 9, 8);

        System.out.print("Original heap: ");
        heap.printHeap();

        removed = heap.remove(1);

        System.out.println("Removed: " + removed);
        System.out.print("Updated heap: ");
        heap.printHeap();

        check("Correct middle element removed", removed == 5);
        check("Valid heap", heap.isValidHeap());
        check("Correct size", heap.size() == 6);

        // Test 3: Remove the last element
        System.out.println("\nTest 3: Remove Last Element");

        heap = createHeap(2, 5, 7, 10, 12, 9, 8);

        removed = heap.remove(heap.size() - 1);

        System.out.println("Removed: " + removed);
        heap.printHeap();

        check("Correct last element removed", removed == 8);
        check("Valid heap", heap.isValidHeap());
        check("Correct size", heap.size() == 6);

        // Test 4: Removal requiring bubbleUp
        System.out.println("\nTest 4: Bubble Up");

        heap = createHeap(1, 10, 2, 20, 30, 3, 4);

        System.out.print("Original heap: ");
        heap.printHeap();

        removed = heap.remove(3);

        System.out.println("Removed: " + removed);
        System.out.print("Updated heap: ");
        heap.printHeap();

        check("Correct element removed", removed == 20);
        check("Replacement bubbled up", heap.get(1) == 4);
        check("Valid heap", heap.isValidHeap());

        // Test 5: Removal requiring trickleDown
        System.out.println("\nTest 5: Trickle Down");

        heap = createHeap(1, 3, 2, 7, 8, 5, 10);

        System.out.print("Original heap: ");
        heap.printHeap();

        removed = heap.remove(1);

        System.out.println("Removed: " + removed);
        System.out.print("Updated heap: ");
        heap.printHeap();

        check("Correct element removed", removed == 3);
        check("Replacement trickled down", heap.get(1) == 7);
        check("Valid heap", heap.isValidHeap());

        // Test 6: Remove the only element
        System.out.println("\nTest 6: Single Element");

        heap = createHeap(100);
        removed = heap.remove(0);

        check("Correct element removed", removed == 100);
        check("Heap is empty", heap.size() == 0);
        check("Empty heap is valid", heap.isValidHeap());

        // Test 7: Duplicate values
        System.out.println("\nTest 7: Duplicate Values");

        heap = createHeap(2, 2, 3, 3, 4, 4);

        removed = heap.remove(1);

        check("Correct duplicate removed", removed == 2);
        check("Valid heap", heap.isValidHeap());
        check("Correct size", heap.size() == 5);

        // Test 8: Negative values
        System.out.println("\nTest 8: Negative Values");

        heap = createHeap(-10, -5, 0, 5, 10);

        removed = heap.remove(1);

        check("Correct negative value removed", removed == -5);
        check("Valid heap", heap.isValidHeap());

        // Test 9: Invalid indices
        System.out.println("\nTest 9: Invalid Indices");

        heap = createHeap(1, 2, 3);

        try {
            heap.remove(-1);
            check("Negative index rejected", false);
        } catch (IndexOutOfBoundsException e) {
            check("Negative index rejected", true);
        }

        try {
            heap.remove(heap.size());
            check("Out-of-bounds index rejected", false);
        } catch (IndexOutOfBoundsException e) {
            check("Out-of-bounds index rejected", true);
        }

        // Test 10: Empty heap
        System.out.println("\nTest 10: Empty Heap");

        heap = createHeap();

        try {
            heap.remove(0);
            check("Empty heap removal rejected", false);
        } catch (IndexOutOfBoundsException e) {
            check("Empty heap removal rejected", true);
        }
    }

    public static void largeTests() {

        System.out.println("\n================================");
        System.out.println("Large Randomized Tests");
        System.out.println("================================");

        int[] sizes = {
            10000, 20000, 40000, 80000, 160000
        };

        Random random = new Random(42);

        for (int size : sizes) {

            BinaryHeap<Integer> heap =
                new BinaryHeap<Integer>(Comparator.naturalOrder());

            ArrayList<Integer> inserted = new ArrayList<>();
            ArrayList<Integer> removedValues = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                int value = random.nextInt(1000000);
                heap.add(value);
                inserted.add(value);
            }

            boolean correct = heap.isValidHeap();

            long totalTime = 0;

            while (heap.size() > 0) {

                int index = random.nextInt(heap.size());
                int expected = heap.get(index);

                long start = System.nanoTime();

                int removed = heap.remove(index);

                long end = System.nanoTime();

                totalTime += end - start;

                if (removed != expected) {
                    correct = false;
                }

                removedValues.add(removed);

                // Periodically verify the heap property
                if (heap.size() % 1000 == 0 &&
                    !heap.isValidHeap()) {

                    correct = false;
                }
            }

            // Verify that no elements were lost or duplicated
            Collections.sort(inserted);
            Collections.sort(removedValues);

            if (!inserted.equals(removedValues)) {
                correct = false;
            }

            double milliseconds = totalTime / 1000000.0;

            System.out.println("\nHeap size: " + size);

            System.out.printf(
                "Total removal time: %.4f ms%n",
                milliseconds
            );

            System.out.println(
                "Final heap size: " + heap.size()
            );

            check(
                "Random index removal test",
                correct && heap.size() == 0
            );
        }
    }

    public static void main(String[] args) {

        individualTests();
        largeTests();

        System.out.println("\n================================");
        System.out.println("Test Summary");
        System.out.println("================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
