import java.util.*;

public class sjf {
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

        //input
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter Arrival Time of Process " + pid[i] + ": ");
            arrival[i] = sc.nextInt();
            System.out.print("Enter Burst Time of Process " + pid[i] + ": ");
            burst[i] = sc.nextInt();
            remaining[i] = burst[i];
        }


    //initlialized control variables
        int completed = 0, time = 0, minIndex = -1;
        int shortest = Integer.MAX_VALUE;
        boolean found = false;
        float totalTAT = 0, totalWT = 0;

        while (completed != n) {
            shortest = Integer.MAX_VALUE;
            found = false;

            // Find process with shortest remaining time at this time
            for (int i = 0; i < n; i++) {
                if (arrival[i] <= time && remaining[i] > 0 && remaining[i] < shortest) {
                    shortest = remaining[i];
                    minIndex = i;
                    found = true;
                }
            }

            if (!found) {
                time++;
                continue;
            }

            // Execute 1 unit of this process
            remaining[minIndex]--;
            time++;

            // If completed
            if (remaining[minIndex] == 0) {
                completed++;
                finish[minIndex] = time;
                turnaround[minIndex] = finish[minIndex] - arrival[minIndex];
                waiting[minIndex] = turnaround[minIndex] - burst[minIndex];

                totalTAT += turnaround[minIndex];
                totalWT += waiting[minIndex];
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
