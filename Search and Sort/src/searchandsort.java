import java.util.Arrays;

public class searchandsort {

    // Simple structure for logs
    static class Log {
        String accountId;
        String details;

        public Log(String accountId, String details) {
            this.accountId = accountId;
            this.details = details;
        }

        @Override
        public String toString() {
            return accountId;
        }
    }

    // ============================================================
    // LINEAR SEARCH: O(n)
    // ============================================================
    public int linearSearchFirst(Log[] logs, String targetId) {
        int comparisons = 0;
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].accountId.equals(targetId)) {
                System.out.println("Linear Search: Found at index " + i + " with " + comparisons + " comparisons.");
                return i;
            }
        }
        return -1;
    }

    // ============================================================
    // BINARY SEARCH: O(log n)
    // Requires pre-sorted array. Finds one occurrence and expands to count duplicates.
    // ============================================================
    public void binarySearchAll(Log[] logs, String targetId) {
        int low = 0;
        int high = logs.length - 1;
        int comparisons = 0;
        int foundIndex = -1;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            int res = targetId.compareTo(logs[mid].accountId);

            if (res == 0) {
                foundIndex = mid;
                break;
            } else if (res > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (foundIndex != -1) {
            // Count occurrences by scanning left and right from the found index
            int count = 1;
            int left = foundIndex - 1;
            while (left >= 0 && logs[left].accountId.equals(targetId)) {
                count++;
                left--;
            }
            int right = foundIndex + 1;
            while (right < logs.length && logs[right].accountId.equals(targetId)) {
                count++;
                right++;
            }
            System.out.println("Binary Search: Found index " + foundIndex + " with " + comparisons + " comparisons. Total count: " + count);
        } else {
            System.out.println("Binary Search: ID not found.");
        }
    }

    public static void main(String[] args) {
        searchandsort auditor = new searchandsort();

        // Sample Input
        Log[] logs = {
                new Log("accA", "tx1"),
                new Log("accB", "tx2"),
                new Log("accB", "tx3"),
                new Log("accC", "tx4")
        };

        // Note: For Binary Search, data must be sorted.
        // Our sample is already sorted alphabetically.

        System.out.println("Logs: " + Arrays.toString(logs));

        // 1. Linear Search
        auditor.linearSearchFirst(logs, "accB");

        // 2. Binary Search
        auditor.binarySearchAll(logs, "accB");
    }
}