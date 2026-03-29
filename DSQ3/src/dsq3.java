import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Stack;

public class dsq3 {

    static class Borrower {
        String name;
        int key, priority, arrivalIndex;

        Borrower(String name, int key, int priority, int arrivalIndex) {
            this.name = name;
            this.key  = key;
            this.priority     = priority;
            this.arrivalIndex = arrivalIndex;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        sc.nextLine(); 

        String[] bt = sc.nextLine().trim().split(" "); 
        String[] pt = sc.nextLine().trim().split(" ");     
        sc.close();

        Map<Integer, PriorityQueue<Borrower>> keyQueues = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            String name     = bt[i * 2];
            int    key      = Integer.parseInt(bt[i * 2 + 1]);
            int    priority = Integer.parseInt(pt[i]);

            keyQueues.computeIfAbsent(key, k ->
                new PriorityQueue<>(
                    Comparator.comparingInt((Borrower b) -> b.priority)
                            .thenComparingInt(b -> b.arrivalIndex)
                )
            );
            keyQueues.get(key).offer(new Borrower(name, key, priority, i));
        }

        Stack<String> outputStack = new Stack<>();
        for (PriorityQueue<Borrower> pq : keyQueues.values()) {
            while (!pq.isEmpty()) {
                Borrower b = pq.poll();
                outputStack.push(b.name + " | " + b.key);
            }
        }

        new ArrayList<>(outputStack).forEach(System.out::println);
    }
}

