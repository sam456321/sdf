import java.util.*;

public class priority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] priority = new int[n];
        int[] finish = new int[n];
        int[] turnaround = new int[n];
        int[] waiting = new int[n];
        boolean[] done = new boolean[n];

        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter Arrival Time of Process " + pid[i] + ": ");
            arrival[i] = sc.nextInt();
            System.out.print("Enter Burst Time of Process " + pid[i] + ": ");
            burst[i] = sc.nextInt();
            System.out.print("Enter Priority of Process " + pid[i] + " (lower = higher priority): ");
            priority[i] = sc.nextInt();
        }

        int time = 0, completed = 0;
        float totalTAT = 0, totalWT = 0;

        while (completed < n) {
            int idx = -1;
            int highest = Integer.MAX_VALUE;

            // Find the process with highest priority that has arrived
            for (int i = 0; i < n; i++) {
                if (arrival[i] <= time && !done[i] && priority[i] < highest) {
                    highest = priority[i];
                    idx = i;
                }
            }

            if (idx == -1) { // No process has arrived yet
                time++;
                continue;
            }

            // Process execution
            time += burst[idx];
            finish[idx] = time;
            turnaround[idx] = finish[idx] - arrival[idx];
            waiting[idx] = turnaround[idx] - burst[idx];

            totalTAT += turnaround[idx];
            totalWT += waiting[idx];
            done[idx] = true;
            completed++;
        }

        // Display output
        System.out.println("\nProcess\tAT\tBT\tPR\tFT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println(pid[i] + "\t" + arrival[i] + "\t" + burst[i] + "\t" +
                               priority[i] + "\t" + finish[i] + "\t" +
                               turnaround[i] + "\t" + waiting[i]);
        }

        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / n);
        System.out.printf("\nAverage Waiting Time: %.2f\n", totalWT / n);
    }
}
