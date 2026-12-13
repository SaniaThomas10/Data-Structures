
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {

            int N = sc.nextInt();
            int M = sc.nextInt();

            // End of input
            if (N == 0 && M == 0) {
                break;
            }

            int[] jack = new int[N];
            int[] jill = new int[M];

            // Read Jack's CDs
            for (int i = 0; i < N; i++) {
                jack[i] = sc.nextInt();
            }

            // Read Jill's CDs
            for (int j = 0; j < M; j++) {
                jill[j] = sc.nextInt();
            }

            int i = 0;
            int j = 0;
            int count = 0;

            // Compare the sorted arrays
            while (i < N && j < M) {

                if (jack[i] == jill[j]) {

                    // Matching CDs
                    count++;
                    i++;
                    j++;

                } else if (jack[i] < jill[j]) {

                    // Move to Jack's next CD
                    i++;

                } else {

                    // Move to Jill's next CD
                    j++;
                }
            }

            // Print the number of matching CDs
            System.out.println(count);
        }

        sc.close();
    }
}
