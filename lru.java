import java.util.*;

public class lru {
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
        
        int[][] mem = new int[n][frames];  // To store frame states
        int[] lastUsed = new int[frames];  // Track when each frame was last used

        int hit = 0, fault = 0, time = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;
            time++;

            // Check if the page is already in a frame (hit)
            for (int j = 0; j < frames; j++) {
                if (buffer[j] == ref[i]) {
                    found = true;
                    hit++;
                    lastUsed[j] = time;  // Update last used time
                    break;
                }
            }

            // If not found, it's a page fault
            if (!found) {
                int pos = -1, minTime = Integer.MAX_VALUE;

                // Find an empty frame first
                for (int j = 0; j < frames; j++) {
                    if (buffer[j] == -1) {
                        pos = j;
                        break;
                    }
                }

                // If no empty frame, replace LRU page
                if (pos == -1) {
                    for (int j = 0; j < frames; j++) {
                        if (lastUsed[j] < minTime) {
                            minTime = lastUsed[j];
                            pos = j;
                        }
                    }
                }

                // Replace page
                buffer[pos] = ref[i];
                lastUsed[pos] = time;
                fault++;
            }

            // Store current state
            for (int j = 0; j < frames; j++) {
                mem[i][j] = buffer[j];
            }
        }

        // Print vertically
        System.out.println("\nPage Replacement Table (LRU):");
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
