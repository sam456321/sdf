import java.util.*;

public class optimal {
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
        int[][] mem = new int[n][frames];

        int hit = 0, fault = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;

            // Check if page already present (Hit)
            for (int j = 0; j < frames; j++) {
                if (buffer[j] == ref[i]) {
                    found = true;
                    hit++;
                    break;
                }
            }

            // If not present, replace using Optimal logic
            if (!found) {
                fault++;
                int replaceIndex = -1, farthest = i + 1;

                for (int j = 0; j < frames; j++) {
                    if (buffer[j] == -1) {
                        replaceIndex = j;
                        break;
                    }

                    int nextUse = Integer.MAX_VALUE;
                    for (int k = i + 1; k < n; k++) {
                        if (ref[k] == buffer[j]) {
                            nextUse = k;
                            break;
                        }
                    }

                    if (nextUse > farthest) {
                        farthest = nextUse;
                        replaceIndex = j;
                    }
                }

                buffer[replaceIndex] = ref[i];
            }

            // Store frame state for vertical display
            for (int j = 0; j < frames; j++) {
                mem[i][j] = buffer[j];
            }
        }

        // Print Page Replacement Table (Vertical)
        System.out.println("\nPage Replacement Table (Optimal):");
        for (int i = 0; i < frames; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%3s ", (mem[j][i] == -1 ? "-" : mem[j][i]));
            }
            System.out.println();
        }

        System.out.println("\nTotal Hits: " + hit);
        System.out.println("Total Faults: " + fault);
        System.out.printf("Hit Ratio: %.2f\n", (float) hit / n);

        sc.close();
    }
}
