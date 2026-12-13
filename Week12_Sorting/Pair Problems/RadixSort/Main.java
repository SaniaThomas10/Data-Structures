import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] a = {329, 457, 657, 839, 436, 720, 355};

        System.out.println("Original: " + Arrays.toString(a));

        int[] sorted = radixSort(a);

        System.out.println("Sorted: " + Arrays.toString(sorted));
    }

    public static int[] radixSort(int[] a) {

        int[] b = null;

        for (int p = 1; p <= 100; p *= 10) {

            int[] c = new int[10];
            b = new int[a.length];

            for (int i = 0; i < a.length; i++) {
                c[(a[i] / p) % 10]++;
            }

            for (int i = 1; i < 10; i++) {
                c[i] += c[i - 1];
            }

            for (int i = a.length - 1; i >= 0; i--) {
                b[--c[(a[i] / p) % 10]] = a[i];
            }

            a = b;
        }

        return b;
    }
}