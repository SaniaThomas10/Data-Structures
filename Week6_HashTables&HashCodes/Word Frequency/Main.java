import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static ChainedHashTable<Pair<String, Integer>>
            countWords(int limit) throws FileNotFoundException {

        ChainedHashTable<Pair<String, Integer>> table =
                new ChainedHashTable<>();

        Scanner scanner = new Scanner(new File("pride.txt"));

        int count = 0;

        while (scanner.hasNext() && count < limit) {

            String word = scanner.next();

            Pair<String, Integer> pair =
                    new Pair<>(word, 1);

            Pair<String, Integer> existing =
                    table.find(pair);

            if (existing == null) {
                table.add(pair);
            } else {
                existing.value++;
            }

            count++;
        }

        scanner.close();

        return table;
    }

    public static void main(String[] args)
            throws FileNotFoundException {

        int[] sizes = {10000, 20000, 40000, 80000};

        System.out.println("Word Frequency Timing Results");
        System.out.println("-----------------------------");

        for (int N : sizes) {

            long start = System.nanoTime();

            ChainedHashTable<Pair<String, Integer>> table =
                    countWords(N);

            long end = System.nanoTime();

            double time = (end - start) / 1000000.0;

            System.out.printf(
                    "N = %,d | Time = %.3f ms%n", N, time);
        }

        // Count words in the entire book
        ChainedHashTable<Pair<String, Integer>> fullTable =
                countWords(Integer.MAX_VALUE);

        String[] words = {
                "husband", "wife", "Elizabeth", "Darcy"
        };

        System.out.println("\nWord Frequencies");
        System.out.println("-----------------------------");

        for (String word : words) {

            Pair<String, Integer> result =
                    fullTable.find(new Pair<>(word, 0));

            if (result != null) {
                System.out.println(word + ": " + result.value);
            } else {
                System.out.println(word + ": 0");
            }
        }
    }
}