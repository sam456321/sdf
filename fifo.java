import java.util.*;

public class fifo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int frames = sc.nextInt();

        System.out.print("Enter length of reference string: ");
        int n = sc.nextInt();

        int[] ref = new int[n];
        System.out.println("Enter reference string:");
        for (int i = 0; i < n; i++) {
            ref[i] = sc.nextInt();
        }

        int[] buffer = new int[frames];
        Arrays.fill(buffer, -1);

        int pointer = 0, hit = 0, fault = 0;
        int[][] mem = new int[n][frames]; // store frame states for vertical display

        for (int i = 0; i < n; i++) {
            boolean found = false;

            // Check for hit
            for (int j = 0; j < frames; j++) {
                if (buffer[j] == ref[i]) {
                    found = true;
                    hit++;
                    break;
                }
            }

            // Page fault
            if (!found) {
                buffer[pointer] = ref[i];
                pointer = (pointer + 1) % frames;
                fault++;
            }

            // Save current frame state
            for (int j = 0; j < frames; j++) {
                mem[i][j] = buffer[j];
            }
        }

        // Print vertically
        System.out.println("\nPage Replacement Table (FIFO):");
        for (int i = 0; i < frames; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%3s ", (mem[j][i] == -1 ? "-" : mem[j][i]));
            }
            System.out.println();
        }

        System.out.println("\nTotal Hits: " + hit);
        System.out.println("Total Faults: " + fault);
        System.out.printf("Hit Ratio: %.2f\n", (float) hit / n);
    }
}
