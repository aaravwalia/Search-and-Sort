import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class searchandsort {

    // Trade structure for Market Analysis
    static class Trade {
        String id;
        int volume;

        public Trade(String id, int volume) {
            this.id = id;
            this.volume = volume;
        }

        @Override
        public String toString() {
            return id + ":" + volume;
        }
    }

    // ============================================================
    // MERGE SORT: O(n log n) - Stable & Guaranteed
    // ============================================================
    public void mergeSort(Trade[] trades, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(trades, left, mid);
            mergeSort(trades, mid + 1, right);

            merge(trades, left, mid, right);
        }
    }

    private void merge(Trade[] trades, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Trade[] L = new Trade[n1];
        Trade[] R = new Trade[n2];

        for (int i = 0; i < n1; ++i) L[i] = trades[left + i];
        for (int j = 0; j < n2; ++j) R[j] = trades[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].volume <= R[j].volume) { // "<=" ensures stability
                trades[k] = L[i];
                i++;
            } else {
                trades[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) trades[k++] = L[i++];
        while (j < n2) trades[k++] = R[j++];
    }

    // ============================================================
    // QUICK SORT: O(n log n) average - In-place (DESCENDING)
    // ============================================================
    public void quickSortDesc(Trade[] trades, int low, int high) {
        if (low < high) {
            int pi = partitionDesc(trades, low, high);
            quickSortDesc(trades, low, pi - 1);
            quickSortDesc(trades, pi + 1, high);
        }
    }

    private int partitionDesc(Trade[] trades, int low, int high) {
        // Using high element as pivot
        int pivot = trades[high].volume;
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Change to ">" for descending order
            if (trades[j].volume > pivot) {
                i++;
                Trade temp = trades[i];
                trades[i] = trades[j];
                trades[j] = temp;
            }
        }
        Trade temp = trades[i + 1];
        trades[i + 1] = trades[high];
        trades[high] = temp;

        return i + 1;
    }

    // ============================================================
    // UTILITIES: MERGING SESSIONS & TOTAL VOLUME
    // ============================================================
    public long computeTotalVolume(Trade[] trades) {
        long total = 0;
        for (Trade t : trades) total += t.volume;
        return total;
    }

    public static void main(String[] args) {
        searchandsort analyzer = new searchandsort();

        Trade[] morning = {
                new Trade("t3", 500),
                new Trade("t1", 100),
                new Trade("t2", 300)
        };

        // 1. Merge Sort (Ascending)
        analyzer.mergeSort(morning, 0, morning.length - 1);
        System.out.println("MergeSort (asc): " + Arrays.toString(morning));

        // 2. Quick Sort (Descending)
        Trade[] afternoon = {
                new Trade("t3", 500),
                new Trade("t1", 100),
                new Trade("t2", 300)
        };
        analyzer.quickSortDesc(afternoon, 0, afternoon.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(afternoon));

        // 3. Combined Analysis
        long total = analyzer.computeTotalVolume(morning);
        System.out.println("Total Volume: " + total);
    }
}