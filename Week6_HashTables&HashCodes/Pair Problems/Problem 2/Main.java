import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {

            int n = scanner.nextInt();

            if (n == 0)
                break;

            HashMap<String, Integer> combinations =
                    new HashMap<>();

            int maxFrequency = 0;

            for (int i = 0; i < n; i++) {

                int[] courses = new int[5];

                for (int j = 0; j < 5; j++) {
                    courses[j] = scanner.nextInt();
                }

                // Make course order irrelevant
                Arrays.sort(courses);

                String key = Arrays.toString(courses);

                int frequency =
                        combinations.getOrDefault(key, 0) + 1;

                combinations.put(key, frequency);

                maxFrequency = Math.max(
                        maxFrequency, frequency);
            }

            int total = 0;

            for (int frequency : combinations.values()) {

                if (frequency == maxFrequency) {
                    total += frequency;
                }
            }

            System.out.println(total);
        }

        scanner.close();
    }
}