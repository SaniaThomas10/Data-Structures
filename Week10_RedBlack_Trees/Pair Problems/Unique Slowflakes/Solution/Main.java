
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringBuilder output = new StringBuilder();

        int testCases = Integer.parseInt(br.readLine().trim());

        for (int t = 0; t < testCases; t++) {

            int n = Integer.parseInt(br.readLine().trim());

            HashMap<Integer, Integer> lastSeen = new HashMap<>();

            int left = 0;
            int maxLength = 0;

            for (int right = 0; right < n; right++) {

                int snowflake = Integer.parseInt(
                        br.readLine().trim());

                // Store the current index and retrieve the previous index
                Integer previous = lastSeen.put(snowflake, right);

                // Move the window if a duplicate is found
                if (previous != null && previous >= left) {
                    left = previous + 1;
                }

                // Update the maximum package size
                maxLength = Math.max(
                        maxLength, right - left + 1);
            }

            output.append(maxLength).append('\n');
        }

        System.out.print(output);
    }
}
