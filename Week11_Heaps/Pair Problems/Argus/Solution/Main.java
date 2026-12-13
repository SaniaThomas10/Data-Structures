
import java.util.Scanner;
import java.util.PriorityQueue;

public class Main {

    static class Query implements Comparable<Query> {
        int id;
        int period;
        int nextTime;

        public Query(int id, int period) {
            this.id = id;
            this.period = period;
            this.nextTime = period;
        }

        @Override
        public int compareTo(Query other) {
            // Compare execution times first
            if (this.nextTime != other.nextTime) {
                return Integer.compare(this.nextTime, other.nextTime);
            }

            // If execution times are equal, compare query IDs
            return Integer.compare(this.id, other.id);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PriorityQueue<Query> heap = new PriorityQueue<>();

        // Read and register queries
        while (scanner.hasNext()) {
            String command = scanner.next();

            if (command.equals("#")) {
                break;
            }

            int id = scanner.nextInt();
            int period = scanner.nextInt();

            heap.add(new Query(id, period));
        }

        int k = scanner.nextInt();

        // Process the first k query results
        for (int i = 0; i < k; i++) {
            Query query = heap.poll();

            System.out.println(query.id);

            // Schedule the query's next execution
            query.nextTime += query.period;

            // Insert the query back into the heap
            heap.add(query);
        }

        scanner.close();
    }
}
