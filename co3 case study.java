
import java.util.*;

class Graph {
    private int V;
    private List<List<int[]>> adj;
    private List<int[]> edges;

    Graph(int v) {
        V = v;
        adj = new ArrayList<>();
        edges = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});
        edges.add(new int[]{u, v, w});
    }

    void bfs(int start, int end, String[] cities) {
        boolean[] visited = new boolean[V];
        int[] parent = new int[V];
        Arrays.fill(parent, -1);
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == end) break;
            for (int[] nb : adj.get(curr)) {
                if (!visited[nb[0]]) {
                    visited[nb[0]] = true;
                    parent[nb[0]] = curr;
                    queue.add(nb[0]);
                }
            }
        }
        List<String> path = new ArrayList<>();
        for (int at = end; at != -1; at = parent[at]) path.add(cities[at]);
        Collections.reverse(path);
        System.out.println("BFS Shortest Route (" + cities[start] + " to " + cities[end] + "): " + path);
    }

    void dfs(int start, String[] cities) {
        boolean[] visited = new boolean[V];
        List<String> order = new ArrayList<>();
        dfsRec(start, visited, order, cities);
        System.out.println("DFS Reachable from " + cities[start] + ": " + order);
    }

    private void dfsRec(int node, boolean[] visited, List<String> order, String[] cities) {
        visited[node] = true;
        order.add(cities[node]);
        for (int[] nb : adj.get(node)) {
            if (!visited[nb[0]]) dfsRec(nb[0], visited, order, cities);
        }
    }

    void kruskalMST(String[] cities) {
        edges.sort((a, b) -> a[2] - b[2]);
        int[] parent = new int[V], rank = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;

        System.out.println("\nKruskal's MST - Cheapest TravelFlow Network:");
        int totalCost = 0, edgesAdded = 0;
        for (int[] edge : edges) {
            int pu = find(parent, edge[0]), pv = find(parent, edge[1]);
            if (pu != pv) {
                union(parent, rank, pu, pv);
                System.out.printf("  Added: %s -- %s  [INR %d]%n",
                    cities[edge[0]], cities[edge[1]], edge[2]);
                totalCost += edge[2];
                edgesAdded++;
                if (edgesAdded == V - 1) break;
            }
        }
        System.out.println("  Total MST Cost: INR " + totalCost);
    }

    private int find(int[] parent, int i) {
        if (parent[i] != i) parent[i] = find(parent, parent[i]);
        return parent[i];
    }

    private void union(int[] parent, int[] rank, int x, int y) {
        if (rank[x] < rank[y]) parent[x] = y;
        else if (rank[x] > rank[y]) parent[y] = x;
        else { parent[y] = x; rank[x]++; }
    }
}

public class TravelFlowGraph {
    public static void main(String[] args) {
        String[] cities = {"Hyderabad", "Mumbai", "Delhi", "Chennai", "Kolkata",
                           "Bangalore", "Pune", "Jaipur"};
        Graph g = new Graph(8);

        g.addEdge(0, 1, 4200);  // Hyderabad - Mumbai
        g.addEdge(0, 2, 5800);  // Hyderabad - Delhi
        g.addEdge(0, 3, 2900);  // Hyderabad - Chennai
        g.addEdge(0, 5, 2100);  // Hyderabad - Bangalore
        g.addEdge(1, 2, 3500);  // Mumbai - Delhi
        g.addEdge(1, 6, 1800);  // Mumbai - Pune
        g.addEdge(2, 7, 3200);  // Delhi - Jaipur
        g.addEdge(2, 4, 6100);  // Delhi - Kolkata
        g.addEdge(3, 5, 2400);  // Chennai - Bangalore
        g.addEdge(4, 2, 6100);  // Kolkata - Delhi
        g.addEdge(5, 6, 3700);  // Bangalore - Pune

        System.out.println("=== TravelFlow - Route Network (BFS + DFS + Kruskal MST) ===");
        System.out.println("Cities: " + Arrays.toString(cities));

        System.out.println("\n--- BFS: Shortest Route (min stops) ---");
        g.bfs(0, 4, cities);
        g.bfs(0, 7, cities);

        System.out.println("\n--- DFS: All Reachable Cities ---");
        g.dfs(0, cities);

        g.kruskalMST(cities);

        System.out.println("\nTime Complexity:");
        System.out.println("  BFS / DFS: O(V + E)");
        System.out.println("  Kruskal MST: O(E log E)");
        System.out.println("Space Complexity: O(V + E)");
    }
}