
import java.util.Scanner;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;

public class Main {

    static int R, C, M, N;

    static boolean[][] water;
    static boolean[][] visited;

    static int even;
    static int odd;

    static ArrayList<int[]> moves;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {

            R = sc.nextInt();
            C = sc.nextInt();
            M = sc.nextInt();
            N = sc.nextInt();

            water = new boolean[R][C];
            visited = new boolean[R][C];

            even = 0;
            odd = 0;

            int W = sc.nextInt();

            // Mark squares containing water
            for (int i = 0; i < W; i++) {

                int x = sc.nextInt();
                int y = sc.nextInt();

                water[x][y] = true;
            }

            // Generate distinct knight movements
            generateMoves();

            // Start BFS at (0, 0)
            bfs();

            System.out.println(
                    "Case " + t + ": " + even + " " + odd);
        }

        sc.close();
    }

    // Generate all distinct movement combinations
    static void generateMoves() {

        moves = new ArrayList<>();

        HashSet<String> unique = new HashSet<>();

        int[][] possible = {
                {M, N},
                {M, -N},
                {-M, N},
                {-M, -N},
                {N, M},
                {N, -M},
                {-N, M},
                {-N, -M}
        };

        for (int[] move : possible) {

            String key = move[0] + "," + move[1];

            // Only add movements that are not duplicates
            if (unique.add(key)) {

                moves.add(move);
            }
        }
    }

    // Check whether a square is valid
    static boolean isValid(int x, int y) {

        return x >= 0 && x < R
                && y >= 0 && y < C
                && !water[x][y];
    }

    // Breadth-First Search
    static void bfs() {

        Queue<int[]> q = new ArrayDeque<>();

        q.add(new int[]{0, 0});

        visited[0][0] = true;

        while (!q.isEmpty()) {

            int[] current = q.remove();

            int x = current[0];
            int y = current[1];

            int count = 0;

            // Examine every distinct knight movement
            for (int[] move : moves) {

                int nx = x + move[0];
                int ny = y + move[1];

                if (isValid(nx, ny)) {

                    // Count every valid neighboring square
                    count++;

                    // Only visit each square once
                    if (!visited[nx][ny]) {

                        visited[nx][ny] = true;

                        q.add(new int[]{nx, ny});
                    }
                }
            }

            // Classify the current square
            if (count % 2 == 0) {

                even++;

            } else {

                odd++;
            }
        }
    }
}
