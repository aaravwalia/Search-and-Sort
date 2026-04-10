import java.util.Arrays;

public class searchandsort {

    // Asset structure for Portfolio Management
    static class Asset {
        String ticker;
        double returnRate;
        double volatility;

        public Asset(String ticker, double returnRate, double volatility) {
            this.ticker = ticker;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        @Override
        public String toString() {
            return ticker + ":" + returnRate + "% (Vol:" + volatility + ")";
        }
    }

    // ============================================================
    // MERGE SORT: Stable Asset Sorting (Ascending)
    // ============================================================
    public void mergeSortAssets(Asset[] assets, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortAssets(assets, left, mid);
            mergeSortAssets(assets, mid + 1, right);
            merge(assets, left, mid, right);
        }
    }

    private void merge(Asset[] assets, int left, int mid, int right) {
        Asset[] temp = new Asset[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            // Stable: <= ensures order is preserved for equal returnRates
            if (assets[i].returnRate <= assets[j].returnRate) {
                temp[k++] = assets[i++];
            } else {
                temp[k++] = assets[j++];
            }
        }
        while (i <= mid) temp[k++] = assets[i++];
        while (j <= right) temp[k++] = assets[j++];

        for (int p = 0; p < temp.length; p++) {
            assets[left + p] = temp[p];
        }
    }

    // ============================================================
    // QUICK SORT: Descending Returns + Ascending Volatility
    // Strategy: Median-of-Three Pivot Selection
    // ============================================================
    public void quickSortAssets(Asset[] assets, int low, int high) {
        if (low < high) {
            // Optimization: Median-of-Three pivot selection
            int pivotIndex = partition(assets, low, high);
            quickSortAssets(assets, low, pivotIndex - 1);
            quickSortAssets(assets, pivotIndex + 1, high);
        }
    }

    private int partition(Asset[] assets, int low, int high) {
        int mid = low + (high - low) / 2;

        // Median-of-three logic: Sort low, mid, and high elements
        if (assets[mid].returnRate > assets[low].returnRate) swap(assets, mid, low);
        if (assets[high].returnRate > assets[low].returnRate) swap(assets, high, low);
        if (assets[high].returnRate > assets[mid].returnRate) swap(assets, high, mid);

        // Use mid as the pivot and move to high-1 for partitioning
        Asset pivot = assets[mid];
        swap(assets, mid, high - 1);

        int i = low;
        int j = high - 1;

        while (true) {
            // Finding elements that should be on the other side of pivot
            // Primary: ReturnRate (DESC), Secondary: Volatility (ASC)
            while (compareAssets(assets[++i], pivot) > 0);
            while (compareAssets(assets[--j], pivot) < 0);
            if (i >= j) break;
            swap(assets, i, j);
        }
        swap(assets, i, high - 1);
        return i;
    }

    private int compareAssets(Asset a, Asset b) {
        if (a.returnRate != b.returnRate) {
            return Double.compare(a.returnRate, b.returnRate); // Higher is better
        }
        // If returns are equal, lower volatility is better (ASC)
        return Double.compare(b.volatility, a.volatility);
    }

    private void swap(Asset[] assets, int i, int j) {
        Asset temp = assets[i];
        assets[i] = assets[j];
        assets[j] = temp;
    }

    public static void main(String[] args) {
        searchandsort manager = new searchandsort();

        Asset[] portfolio = {
                new Asset("AAPL", 12.0, 1.5),
                new Asset("TSLA", 8.0, 3.2),
                new Asset("GOOG", 15.0, 1.8),
                new Asset("MSFT", 12.0, 1.1) // Tie with AAPL on return
        };

        // 1. Merge Sort (Ascending & Stable)
        Asset[] mergeData = portfolio.clone();
        manager.mergeSortAssets(mergeData, 0, mergeData.length - 1);
        System.out.println("Merge Sort (Asc): " + Arrays.toString(mergeData));

        // 2. Quick Sort (Desc Returns + Asc Volatility)
        Asset[] quickData = portfolio.clone();
        manager.quickSortAssets(quickData, 0, quickData.length - 1);
        System.out.println("Quick Sort (Desc/Vol): " + Arrays.toString(quickData));
    }
}