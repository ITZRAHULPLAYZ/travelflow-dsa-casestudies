import java.util.*;

public class TravelFlow {

    // ─────────────────────────────────────────────
    // 1. 0/1 KNAPSACK — Best Attractions in Budget
    // ─────────────────────────────────────────────
    static void knapsack() {
        String[] names  = {"Charminar", "Golconda Fort", "Hussain Sagar",
                           "Ramoji Film City", "Birla Mandir",
                           "Salar Jung Museum", "Nehru Zoo Park"};
        int[]    costs  = {500, 1200, 800, 2500, 300, 600, 400};
        int[]    values = {90,   95,  85,   92,  70,  88,  75};
        int      budget = 5000;
        int      n      = names.length;

        // Build DP table
        int[][] dp = new int[n + 1][budget + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= budget; w++) {
                dp[i][w] = dp[i - 1][w];
                if (costs[i - 1] <= w)
                    dp[i][w] = Math.max(dp[i][w],
                                dp[i - 1][w - costs[i - 1]] + values[i - 1]);
            }
        }

        // Traceback to find selected items
        List<String> selected = new ArrayList<>();
        int totalCost = 0;
        int w = budget;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selected.add(names[i - 1]);
                totalCost += costs[i - 1];
                w -= costs[i - 1];
            }
        }
        Collections.reverse(selected);

        System.out.println("--- 0/1 Knapsack: Best Attractions within Budget INR " + budget + " ---");
        System.out.println("Attractions Available:");
        for (int i = 0; i < n; i++)
            System.out.printf("  %-18s | Cost: INR %-5d | Value: %d%n",
                names[i], costs[i], values[i]);
        System.out.println("\nBudget: INR " + budget);
        System.out.println("Optimal Selection: " + selected);
        System.out.println("Total Cost Used   : INR " + totalCost);
        System.out.println("Total Value Score : " + dp[n][budget]);
    }

    // ─────────────────────────────────────────────
    // 2. LCS — Common Cities Between Itineraries
    // ─────────────────────────────────────────────
    static void lcs() {
        String[] A = {"Hyderabad", "Mumbai", "Delhi", "Jaipur"};
        String[] B = {"Chennai", "Mumbai", "Hyderabad", "Kolkata"};
        int m = A.length, n = B.length;

        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                if (A[i - 1].equals(B[j - 1]))
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);

        // Traceback LCS sequence
        List<String> lcsSeq = new ArrayList<>();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (A[i - 1].equals(B[j - 1])) {
                lcsSeq.add(A[i - 1]);
                i--; j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        Collections.reverse(lcsSeq);

        System.out.println("\n--- LCS: Common Cities Between Two Itineraries ---");
        System.out.println("Traveller A: " + Arrays.toString(A));
        System.out.println("Traveller B: " + Arrays.toString(B));
        System.out.println("LCS Result : " + lcsSeq + "  (length = " + lcsSeq.size() + ")");
        System.out.println("Trip-sharing possible for " + lcsSeq.size() + " common cities.");
    }

    // ─────────────────────────────────────────────
    // 3. EDIT DISTANCE — Fuzzy City Search
    // ─────────────────────────────────────────────
    static int editDistance(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],   // replace
                                   Math.min(dp[i - 1][j],         // delete
                                            dp[i][j - 1]));       // insert
            }
        }
        return dp[m][n];
    }

    static void fuzzySearch() {
        String[][] queries = {
            {"Hyderbad",  "Hyderabad"},
            {"Mumabi",    "Mumbai"},
            {"Dlehi",     "Delhi"}
        };

        System.out.println("\n--- Edit Distance: Fuzzy City Search ---");
        for (String[] q : queries)
            System.out.printf("Input : '%-10s' -> Edit Distance to '%-10s' : %d%n",
                q[0], q[1], editDistance(q[0], q[1]));

        System.out.println("Auto-correct: 'Hyderbad' => 'Hyderabad' (" +
            editDistance("Hyderbad", "Hyderabad") + " fix needed)");
    }

    // ─────────────────────────────────────────────
    // MAIN
    // ─────────────────────────────────────────────
    public static void main(String[] args) {
        System.out.println("=== TravelFlow - Smart Itinerary Planner (DP Algorithms) ===\n");

        knapsack();
        lcs();
        fuzzySearch();

        System.out.println("\nTime Complexity:");
        System.out.println("  0/1 Knapsack  : O(N x W)  [N = items, W = budget capacity]");
        System.out.println("  LCS           : O(M x N)  [M, N = itinerary lengths]");
        System.out.println("  Edit Distance : O(M x N)  [M, N = city name lengths]");
        System.out.println("Space Complexity: O(N x W) for Knapsack, O(M x N) for LCS/Edit Distance");
        System.out.println("\nProcess finished with exit code 0");
    }
}
