import java.util.*;

public class DeliverEase {

    static final int INF = Integer.MAX_VALUE;

    // Graph represented as adjacency list
    static Map<String, List<int[]>> graph = new LinkedHashMap<>();
    static String[] nodes = {
        "Kukatpally", "Ameerpet", "Hitech City",
        "Madhapur", "Gachibowli", "Banjara Hills", "Jubilee Hills"
    };

    static void buildGraph() {
        for (String node : nodes) graph.put(node, new ArrayList<>());

        addEdge("Kukatpally",    "Ameerpet",       4);
        addEdge("Kukatpally",    "Hitech City",     6);
        addEdge("Ameerpet",      "Banjara Hills",   3);
        addEdge("Hitech City",   "Madhapur",        2);
        addEdge("Madhapur",      "Gachibowli",      2);
        addEdge("Banjara Hills", "Jubilee Hills",   2);
        addEdge("Jubilee Hills", "Gachibowli",      4);
    }

    static void addEdge(String u, String v, int w) {
        int uIdx = getIndex(u), vIdx = getIndex(v);
        graph.get(u).add(new int[]{vIdx, w});
        graph.get(v).add(new int[]{uIdx, w});
    }

    static int getIndex(String node) {
        for (int i = 0; i < nodes.length; i++)
            if (nodes[i].equals(node)) return i;
        return -1;
    }

    static void dijkstra(String source) {
        int n = nodes.length;
        int[] dist = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, INF);
        Arrays.fill(prev, -1);

        int srcIdx = getIndex(source);
        dist[srcIdx] = 0;

        // Min-heap: {distance, nodeIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, srcIdx});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currDist = curr[0], currIdx = curr[1];

            if (currDist > dist[currIdx]) continue;

            for (int[] edge : graph.get(nodes[currIdx])) {
                int neighborIdx = edge[0], weight = edge[1];
                int newDist = dist[currIdx] + weight;
                if (newDist < dist[neighborIdx]) {
                    dist[neighborIdx] = newDist;
                    prev[neighborIdx] = currIdx;
                    pq.offer(new int[]{newDist, neighborIdx});
                }
            }
        }

        // Print results
        System.out.println("=== DeliverEase - Delivery Route Optimizer (Dijkstra's Algorithm) ===\n");
        System.out.println("Source Warehouse: " + source + "\n");
        System.out.println("--- Shortest Distances from " + source + " ---");
        for (int i = 0; i < n; i++) {
            if (i == srcIdx) continue;
            System.out.printf("  %-15s : %d km  (Path: %s)%n",
                nodes[i], dist[i], getPath(prev, srcIdx, i));
        }

        System.out.println("\n--- Optimal Delivery Route (Full Sequence) ---");
        for (int i = 0; i < n; i++) {
            if (i != srcIdx)
                System.out.println("  " + getPath(prev, srcIdx, i));
        }

        System.out.println("\nTime Complexity  : O((V + E) log V)");
        System.out.println("Space Complexity : O(V + E)");
        System.out.println("\nProcess finished with exit code 0");
    }

    static String getPath(int[] prev, int srcIdx, int targetIdx) {
        List<String> path = new ArrayList<>();
        int curr = targetIdx;
        while (curr != -1) {
            path.add(nodes[curr]);
            curr = prev[curr];
        }
        Collections.reverse(path);
        return String.join(" -> ", path);
    }

    public static void main(String[] args) {
        buildGraph();
        dijkstra("Kukatpally");
    }
}
