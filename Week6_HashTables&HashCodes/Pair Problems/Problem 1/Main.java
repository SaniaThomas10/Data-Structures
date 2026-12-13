import ods.LinearHashTable;
import ods.RobinHoodHashTable;

public class Main {

    public static void test(
            String name,
            LinearHashTable<Integer> table,
            int N) {

        // Measure insertion time
        long startAdd = System.nanoTime();

        for (int i = 0; i < N; i++) {
            table.add(i);
        }

        long endAdd = System.nanoTime();

        // Measure removal time
        long startRemove = System.nanoTime();

        for (int i = 0; i < N; i++) {
            table.remove(i);
        }

        long endRemove = System.nanoTime();

        double addTime =
                (endAdd - startAdd) / 1000000.0;

        double removeTime =
                (endRemove - startRemove) / 1000000.0;

        double totalTime = addTime + removeTime;

        System.out.println(name);

        System.out.printf(
                "Add Time: %.3f ms%n", addTime);

        System.out.printf(
                "Remove Time: %.3f ms%n", removeTime);

        System.out.printf(
                "Total Time: %.3f ms%n", totalTime);

        System.out.println(
                "Final Size: " + table.size());

        System.out.println();
    }

    public static void main(String[] args) {

        int[] sizes = {
                10000, 20000, 40000, 80000
        };

        // Warm up the JVM
        LinearHashTable<Integer> warmup1 =
                new LinearHashTable<>(-1);

        RobinHoodHashTable<Integer> warmup2 =
                new RobinHoodHashTable<>(-1);

        for (int i = 0; i < 20000; i++) {
            warmup1.add(i);
            warmup2.add(i);
        }

        for (int i = 0; i < 20000; i++) {
            warmup1.remove(i);
            warmup2.remove(i);
        }

        System.out.println("Hash Table Comparison");
        System.out.println("=====================");

        for (int N : sizes) {

            System.out.printf("N = %,d%n", N);
            System.out.println("---------------------");

            test(
                "Original LinearHashTable",
                new LinearHashTable<Integer>(-1),
                N
            );

            test(
                "Modified RobinHoodHashTable",
                new RobinHoodHashTable<Integer>(-1),
                N
            );
        }
    }
}