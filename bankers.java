import java.util.Scanner;

public class bankers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes and resources: ");
        int n = sc.nextInt(), r = sc.nextInt();

        int[][] alloc = new int[n][r];
        int[][] max = new int[n][r];
        int[][] need = new int[n][r];
        int[] avail = new int[r];
        boolean[] done = new boolean[n];

        System.out.println("Enter allocation matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < r; j++) {
                alloc[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter max matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < r; j++) {
                max[i][j] = sc.nextInt();
                need[i][j] = max[i][j] - alloc[i][j];
            }
        }

        System.out.println("Enter available resources:");
        for (int j = 0; j < r; j++) {
            avail[j] = sc.nextInt();
        }

        int count = 0;
        while (count < n) {
            boolean allocated = false;

            for (int i = 0; i < n; i++) {
                if (!done[i]) {
                    int j;
                    for (j = 0; j < r; j++) {
                        if (need[i][j] > avail[j]) {
                            break;
                        }
                    }

                    if (j == r) { // all resources available
                        for (j = 0; j < r; j++) {
                            avail[j] += alloc[i][j];
                        }
                        System.out.println("Process " + i + " completed");
                        done[i] = true;
                        allocated = true;
                        count++;
                    }
                }
            }

            if (!allocated) {
                break; // no allocation possible
            }
        }

        System.out.println(count == n ? "\nSystem is SAFE ✅" : "\nSystem is NOT SAFE ❌");
    }
}
