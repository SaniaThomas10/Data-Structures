
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Continue reading until the end of the input
        while (scanner.hasNextInt()) {

            int n = scanner.nextInt();

            Stack<Integer> stack = new Stack<>();
            Queue<Integer> queue = new LinkedList<>();

            // Max-heap: largest value is removed first
            PriorityQueue<Integer> priorityQueue =
                    new PriorityQueue<>(Collections.reverseOrder());

            boolean isStack = true;
            boolean isQueue = true;
            boolean isPriorityQueue = true;

            for (int i = 0; i < n; i++) {

                int operation = scanner.nextInt();
                int x = scanner.nextInt();

                if (operation == 1) {

                    // Insert into all three data structures
                    stack.push(x);
                    queue.add(x);
                    priorityQueue.add(x);

                } else if (operation == 2) {

                    // Check stack
                    if (isStack) {
                        if (stack.isEmpty() || stack.pop() != x) {
                            isStack = false;
                        }
                    }

                    // Check queue
                    if (isQueue) {
                        if (queue.isEmpty() || queue.poll() != x) {
                            isQueue = false;
                        }
                    }

                    // Check priority queue
                    if (isPriorityQueue) {
                        if (priorityQueue.isEmpty()
                                || priorityQueue.poll() != x) {
                            isPriorityQueue = false;
                        }
                    }
                }
            }

            // Count the remaining possible data structures
            int possible = 0;

            if (isStack) possible++;
            if (isQueue) possible++;
            if (isPriorityQueue) possible++;

            // Print the result
            if (possible == 0) {
                System.out.println("impossible");
            } else if (possible > 1) {
                System.out.println("not sure");
            } else if (isStack) {
                System.out.println("stack");
            } else if (isQueue) {
                System.out.println("queue");
            } else {
                System.out.println("priority queue");
            }
        }

        scanner.close();
    }
}
