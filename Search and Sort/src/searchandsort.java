import java.util.Arrays;

public class searchandsort {

    /**
     * Linear Search: For unsorted bands
     * Checks every element to find an exact threshold match.
     */
    public void linearSearchThreshold(int[] bands, int threshold) {
        int comparisons = 0;
        boolean found = false;
        for (int i = 0; i < bands.length; i++) {
            comparisons++;
            if (bands[i] == threshold) {
                System.out.println("Linear: threshold=" + threshold + " -> found at index " + i + " (" + comparisons + " comps)");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Linear: threshold=" + threshold + " -> not found (" + comparisons + " comps)");
        }
    }

    /**
     * Binary Search: Floor and Ceiling
     * Floor: Largest value <= target
     * Ceiling: Smallest value >= target
     */
    public void binarySearchRange(int[] bands, int target) {
        int low = 0, high = bands.length - 1;
        int floor = -1, ceiling = -1;
        int comps = 0;

        while (low <= high) {
            comps++;
            int mid = low + (high - low) / 2;

            if (bands[mid] == target) {
                floor = ceiling = bands[mid];
                break;
            } else if (bands[mid] < target) {
                floor = bands[mid]; // Potential floor
                low = mid + 1;
            } else {
                ceiling = bands[mid]; // Potential ceiling
                high = mid - 1;
            }
        }

        System.out.println("Binary results for target " + target + " (" + comps + " comps):");
        System.out.println("Floor: " + (floor == -1 ? "None" : floor));
        System.out.println("Ceiling: " + (ceiling == -1 ? "None" : ceiling));
    }

    public static void main(String[] args) {
        searchandsort app = new searchandsort();

        // Sample Input: Sorted risk bands
        int[] riskBands = {10, 25, 50, 100};
        int threshold = 30;

        // 1. Linear Search (Unsorted logic)
        app.linearSearchThreshold(riskBands, threshold);

        // 2. Binary Search Floor/Ceiling
        app.binarySearchRange(riskBands, threshold);
    }
}