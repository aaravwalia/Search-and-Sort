import java.util.ArrayList;
import java.util.List;

public class searchandsort {

    // Transaction inner class for data encapsulation
    static class Transaction {
        String id;
        double fee;
        long timestamp; // Represented as total minutes or epoch

        public Transaction(String id, double fee, long timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + ":" + fee + (timestamp > 0 ? "@" + timestamp : "");
        }
    }

    /**
     * Bubble Sort: Optimized for small batches (<= 100)
     * Requirement: Sort by fee ascending (Stable)
     */
    public void bubbleSort(List<Transaction> list) {
        int n = list.size();
        int swaps = 0;
        int passes = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    // Swap adjacent elements
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            // Early termination if already sorted
            if (!swapped) break;
        }
        System.out.println("BubbleSort (fees): " + list + " // " + passes + " passes, " + swaps + " swaps");
    }

    /**
     * Insertion Sort: For medium batches (100–1,000)
     * Requirement: Sort by fee, then timestamp (Stable)
     */
    public void insertionSort(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            /*
             * Move elements of list[0..i-1] that are greater than key
             * to one position ahead of their current position.
             * Stability is maintained using the '>' operator (not '>=')
             */
            while (j >= 0 && compareTransactions(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + list);
    }

    // Helper for multi-criteria sorting
    private int compareTransactions(Transaction a, Transaction b) {
        if (a.fee != b.fee) {
            return Double.compare(a.fee, b.fee);
        }
        // If fees are equal, sort by timestamp
        return Long.compare(a.timestamp, b.timestamp);
    }

    public void flagOutliers(List<Transaction> list) {
        List<String> outliers = new ArrayList<>();
        for (Transaction t : list) {
            if (t.fee > 50.0) {
                outliers.add(t.id);
            }
        }
        System.out.println("High-fee outliers: " + (outliers.isEmpty() ? "none" : outliers));
    }

    public static void main(String[] args) {
        searchandsort auditor = new searchandsort();

        // Sample Data (Timestamps converted to simple integer minutes for the example)
        List<Transaction> dataForBubble = new ArrayList<>();
        dataForBubble.add(new Transaction("id1", 10.5, 600)); // 10:00
        dataForBubble.add(new Transaction("id2", 25.0, 570)); // 09:30
        dataForBubble.add(new Transaction("id3", 5.0, 615));  // 10:15

        List<Transaction> dataForInsertion = new ArrayList<>(dataForBubble);

        // Run Sorting
        auditor.bubbleSort(dataForBubble);
        auditor.insertionSort(dataForInsertion);
        auditor.flagOutliers(dataForInsertion);
    }
}