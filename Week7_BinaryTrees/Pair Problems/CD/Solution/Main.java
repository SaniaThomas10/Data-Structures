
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

            int count = 0;

            // Compare every CD belonging to Jack
            // with every CD belonging to Jill
            for (int i = 0; i < N; i++) {

                for (int j = 0; j < M; j++) {

                    if (jack[i] == jill[j]) {
                        count++;
                    }
                }
            }

            // Print the number of matching CDs
            System.out.println(count);
        }

        sc.close();
    }
}
