package Assignment;

import java.util.*;

public class CircularTour {
    public static int tour(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> q = new LinkedList<>();
        int balance = 0;
        int i = 0;

        while (q.size() < n) {
            int idx = i % n;
            q.offer(idx);
            balance += petrol[idx] - distance[idx];

            while (!q.isEmpty() && balance < 0) {
                int removed = q.poll();
                balance -= petrol[removed] - distance[removed];
            }

            if (i >= 2 * n && q.isEmpty()) {
                return -1;
            }
            i++;
        }
        return q.isEmpty() ? -1 : q.peek();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] distance = new int[n];

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            distance[i] = sc.nextInt();
        }

        System.out.println(tour(petrol, distance));
    }
}
