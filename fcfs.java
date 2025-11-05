import java.util.*;

public class fcfs {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = s.nextInt();

        int[] pid = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] finish = new int[n];
        int[] turnaround = new int[n];
        int[] waiting = new int[n];

        // Input
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter Arrival Time of Process " + pid[i] + ": ");
            arrival[i] = s.nextInt();
            System.out.print("Enter CPU Burst Time of Process " + pid[i] + ": ");
            burst[i] = s.nextInt();
        }

        // Sort by Arrival Time
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arrival[i] > arrival[j]) {
                    // swap all values
                    int temp = arrival[i]; arrival[i] = arrival[j]; arrival[j] = temp;
                    temp = burst[i]; burst[i] = burst[j]; burst[j] = temp;
                    temp = pid[i]; pid[i] = pid[j]; pid[j] = temp;
                }
            }
        }

        // Calculate finish, turnaround, waiting
        int currentTime = 0;
        float totalTAT = 0, totalWT = 0;

        for (int i = 0; i < n; i++) {
            if (currentTime < arrival[i]) {
                currentTime = arrival[i]; // CPU idle until process arrives
            }
            finish[i] = currentTime + burst[i];
            currentTime = finish[i];

            turnaround[i] = finish[i] - arrival[i];
            waiting[i] = turnaround[i] - burst[i];

            totalTAT += turnaround[i];
            totalWT += waiting[i];
        }

        // Display results
        System.out.println("\nProcess\tAT\tBT\tFT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println(pid[i] + "\t" + arrival[i] + "\t" + burst[i] + "\t" +
                               finish[i] + "\t" + turnaround[i] + "\t" + waiting[i]);
        }

        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / n);
        System.out.printf("\nAverage Waiting Time: %.2f\n", totalWT / n);
    }
}
