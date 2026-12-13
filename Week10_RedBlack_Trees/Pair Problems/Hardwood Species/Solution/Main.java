
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        PrintWriter out = new PrintWriter(
                new BufferedWriter(
                        new OutputStreamWriter(System.out)));

        int testCases = Integer.parseInt(br.readLine().trim());

        String line = br.readLine();

        for (int t = 0; t < testCases; t++) {

            TreeMap<String, Integer> trees = new TreeMap<>();

            int total = 0;

            // Skip blank lines between test cases
            while (line != null && line.isEmpty()) {
                line = br.readLine();
            }

            // Count each species
            while (line != null && !line.isEmpty()) {

                trees.merge(line, 1, Integer::sum);

                total++;

                line = br.readLine();
            }

            // Print a blank line between test cases
            if (t > 0) {
                out.println();
            }

            // TreeMap automatically maintains alphabetical order
            for (Map.Entry<String, Integer> entry : trees.entrySet()) {

                double percentage =
                        100.0 * entry.getValue() / total;

                out.printf(
                        Locale.US,
                        "%s %.4f%n",
                        entry.getKey(),
                        percentage
                );
            }
        }

        out.flush();
    }
}
