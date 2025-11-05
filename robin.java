import java.util.*;

public class robin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] remaining = new int[n];
        int[] finish = new int[n];
        int[] turnaround = new int[n];
        int[] waiting = new int[n];

        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter Arrival Time of Process " + pid[i] + ": ");
            arrival[i] = sc.nextInt();
            System.out.print("Enter Burst Time of Process " + pid[i] + ": ");
            burst[i] = sc.nextInt();
            remaining[i] = burst[i];
        }

        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();

        Queue<Integer> queue = new LinkedList<>();
        int time = 0, completed = 0;
        boolean[] inQueue = new boolean[n];
        float totalTAT = 0, totalWT = 0;

        // Add first arrived process
        int firstArrival = Arrays.stream(arrival).min().getAsInt();
        time = firstArrival;
        for (int i = 0; i < n; i++) {
            if (arrival[i] == time) {
                queue.add(i);
                inQueue[i] = true;
            }
        }

        while (completed < n) {
            if (queue.isEmpty()) {
                // Jump directly to next arrival
                int nextArrival = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (remaining[i] > 0 && arrival[i] > time) {
                        nextArrival = Math.min(nextArrival, arrival[i]);
                    }
                }
                // Handle case where no processes are left (shouldn't happen in a valid loop)
                if (nextArrival == Integer.MAX_VALUE) break; 
                
                time = nextArrival;
                for (int i = 0; i < n; i++) {
                    if (arrival[i] <= time && !inQueue[i] && remaining[i] > 0) {
                        queue.add(i);
                        inQueue[i] = true;
                    }
                }
                continue;
            }

            int idx = queue.poll();
            inQueue[idx] = false;

            int execTime = Math.min(tq, remaining[idx]);
            remaining[idx] -= execTime;
            time += execTime;

            // Add new arrivals during execution
            for (int i = 0; i < n; i++) {
                // *** THIS IS THE FIX ***
                // Only add if it's NOT the process that just ran
                if (i != idx && arrival[i] <= time && !inQueue[i] && remaining[i] > 0) {
                    queue.add(i);
                    inQueue[i] = true;
                }
            }

            if (remaining[idx] == 0) {
                completed++;
                finish[idx] = time;
                turnaround[idx] = finish[idx] - arrival[idx];
                waiting[idx] = turnaround[idx] - burst[idx];
                totalTAT += turnaround[idx];
                totalWT += waiting[idx];
            } else {
                // Add the just-run process back to the queue if it's not finished
                queue.add(idx);
                inQueue[idx] = true;
            }
        }

        System.out.println("\nProcess\tAT\tBT\tFT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println(pid[i] + "\t" + arrival[i] + "\t" + burst[i] + "\t" +
                               finish[i] + "\t" + turnaround[i] + "\t" + waiting[i]);
        }

        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / n);
        System.out.printf("\nAverage Waiting Time: %.2f\n", totalWT / n);
    }
}