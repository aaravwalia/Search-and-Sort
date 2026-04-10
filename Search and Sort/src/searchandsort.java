import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class searchandsort {

    // --- Problem 1: Transaction Data Structure ---
    static class Transaction {
        String id;
        double fee;
        long timestamp;

        public Transaction(String id, double fee, long timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + ":" + fee + (fee > 50 ? " [OUTLIER]" : "");
        }
    }

    // --- Problem 2: Client Data Structure ---
    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        public Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        @Override
        public String toString() {
            return name + ":" + riskScore;
        }
    }

    // ============================================================
    // PROBLEM 1 METHODS: TRANSACTION AUDIT
    // ============================================================

    public void bubbleSortTransactions(List<Transaction> list) {
        int n = list.size();
        int swaps = 0;
        int passes = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break;
        }
        System.out.println("BubbleSort (fees): " + list + " // " + passes + " passes, " + swaps + " swaps");
    }

    public void insertionSortTransactions(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;
            // Sort by fee, then by timestamp (stable)
            while (j >= 0 && (list.get(j).fee > key.fee ||
                    (list.get(j).fee == key.fee && list.get(j).timestamp > key.timestamp))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + list);
    }

    // ============================================================
    // PROBLEM 2 METHODS: RISK RANKING
    // ============================================================

    public void bubbleSortRisk(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble (asc): " + Arrays.toString(clients) + " // Swaps: " + swaps);
    }

    public void insertionSortRiskDesc(Client[] clients) {
        for (int i = 1; i < clients.length; i++) {
            Client key = clients[i];
            int j = i - 1;
            // Sort by riskScore DESC, then accountBalance DESC
            while (j >= 0 && (clients[j].riskScore < key.riskScore ||
                    (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                clients[j + 1] = clients[j];
                j--;
            }
            clients[j + 1] = key;
        }
        System.out.println("Insertion (desc): " + Arrays.toString(clients));
    }

    // ============================================================
    // MAIN EXECUTION
    // ============================================================

    public static void main(String[] args) {
        searchandsort app = new searchandsort();

        // Testing Problem 1: Transactions
        System.out.println("--- Problem 1: Transaction Audit ---");
        List<Transaction> txns = new ArrayList<>();
        txns.add(new Transaction("id1", 10.5, 1000));
        txns.add(new Transaction("id2", 25.0, 930));
        txns.add(new Transaction("id3", 5.0, 1015));

        app.bubbleSortTransactions(new ArrayList<>(txns));
        app.insertionSortTransactions(new ArrayList<>(txns));

        // Testing Problem 2: Clients
        System.out.println("\n--- Problem 2: Client Risk Ranking ---");
        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 12000),
                new Client("clientB", 50, 8000)
        };

        app.bubbleSortRisk(clients.clone());
        app.insertionSortRiskDesc(clients);

        System.out.print("Top 3 risks: ");
        for(int i=0; i<3; i++) System.out.print(clients[i] + (i < 2 ? ", " : ""));
        System.out.println();
    }
}