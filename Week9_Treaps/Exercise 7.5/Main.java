import ods.Treap;

public class Main {

    public static void main(String[] args) {

        int[] sizes = {10000, 20000, 40000, 80000};

        System.out.println("Exercise 7.5 - Treap Rotation Experiment");
        System.out.println();

        System.out.printf("%-12s %-20s %-20s%n",
                "N", "Total Rotations", "Average Rotations");

        System.out.println(
                "----------------------------------------------------");

        for (int n : sizes) {

            // Create a new empty Treap
            Treap<Integer> treap = new Treap<>();

            // Insert the first N positive integers
            for (int i = 1; i <= n; i++) {
                if (!treap.add(i)) {
                    throw new IllegalStateException(
                            "Insertion failed: " + i);
                }
            }

            // Verify the number of inserted elements
            if (treap.size() != n) {
                throw new IllegalStateException(
                        "Incorrect Treap size");
            }

            // Get the total number of rotations
            long totalRotations = treap.getTotalRotations();

            // Calculate the average rotations per add
            double averageRotations =
                    (double) totalRotations / n;

            // Display the results
            System.out.printf("%-12d %-20d %-20.6f%n",
                    n, totalRotations, averageRotations);
        }

        System.out.println();
        System.out.println("Experiment Complete.");
    }
}