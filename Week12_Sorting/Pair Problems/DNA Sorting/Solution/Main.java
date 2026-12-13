
import java.io.*;
import java.util.*;

public class Main {

    // Store a DNA string and its inversion count
    static class DNA {

        String sequence;
        int inversions;

        DNA(String sequence) {
            this.sequence = sequence;
            this.inversions = countInversions(sequence);
        }
    }

    // Calculate the number of inversions
    public static int countInversions(String s) {

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {

                if (s.charAt(i) > s.charAt(j)) {
                    count++;
                }
            }
        }

        return count;
    }

    // Merge-sort adapted from Open Data Structures
    public static void mergeSort(DNA[] a) {

        if (a.length <= 1) {
            return;
        }

        DNA[] a0 = Arrays.copyOfRange(
                a, 0, a.length / 2);

        DNA[] a1 = Arrays.copyOfRange(
                a, a.length / 2, a.length);

        mergeSort(a0);
        mergeSort(a1);

        merge(a0, a1, a);
    }

    // Merge two sorted arrays
    public static void merge(DNA[] a0, DNA[] a1, DNA[] a) {

        int i0 = 0;
        int i1 = 0;

        for (int i = 0; i < a.length; i++) {

            if (i0 == a0.length) {

                a[i] = a1[i1++];

            } else if (i1 == a1.length) {

                a[i] = a0[i0++];

            } else if (a0[i0].inversions <= a1[i1].inversions) {

                a[i] = a0[i0++];

            } else {

                a[i] = a1[i1++];
            }
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        PrintWriter out = new PrintWriter(
                new BufferedWriter(
                        new OutputStreamWriter(System.out)));

        String line = br.readLine();

        // Skip unexpected blank lines
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }

        if (line == null) {
            return;
        }

        int testCases = Integer.parseInt(line.trim());

        for (int t = 0; t < testCases; t++) {

            line = br.readLine();

            // Skip blank lines between datasets
            while (line != null && line.trim().isEmpty()) {
                line = br.readLine();
            }

            StringTokenizer st = new StringTokenizer(line);

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            DNA[] sequences = new DNA[m];

            // Read the DNA strings
            for (int i = 0; i < m; i++) {

                String sequence = br.readLine().trim();

                sequences[i] = new DNA(sequence);
            }

            // Sort by inversion count
            mergeSort(sequences);

            // Blank line between test cases
            if (t > 0) {
                out.println();
            }

            // Print sorted DNA strings
            for (DNA dna : sequences) {
                out.println(dna.sequence);
            }
        }

        out.flush();
    }
}
