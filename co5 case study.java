public class SortVision {

    static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left    = 2 * i + 1;
        int right   = 2 * i + 2;

        if (left  < n && arr[left]  > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }

    static void heapSort(int[] arr) {
        int n = arr.length;

        // Phase 1: Build Max-Heap (bottom-up)
        System.out.println("--- Phase 1: Build Max-Heap ---");
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);
        System.out.println("  Max-Heap built: " + arrayToString(arr));

        // Phase 2: Extract elements one by one
        System.out.println("\n--- Phase 2: Extraction + Heapify ---");
        for (int i = n - 1; i > 0; i--) {
            // Swap root (max) with last element
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            System.out.printf("  Step %d: Swap root %d with last -> heapify%n",
                n - i, arr[i]);

            // Heapify the reduced heap
            heapify(arr, i, 0);
        }
    }

    static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        int[] salaries = {72000, 45000, 88000, 31000, 95000,
                          60000, 50000, 78000, 41000, 67000};

        System.out.println("=== SortVision - Data Pipeline Sorter (Heap Sort) ===\n");
        System.out.println("--- Input Dataset: Employee Salaries (INR) ---");
        System.out.println("  Unsorted Array: " + arrayToString(salaries) + "\n");

        heapSort(salaries);

        System.out.println("\n--- Sorted Output (Ascending Order) ---");
        System.out.println("  " + arrayToString(salaries));

        System.out.println("\nTime Complexity  : O(N log N)  [Best, Avg, Worst — all identical]");
        System.out.println("Space Complexity : O(1)        [In-place, no auxiliary array]");
        System.out.println("\nProcess finished with exit code 0");
    }
}
