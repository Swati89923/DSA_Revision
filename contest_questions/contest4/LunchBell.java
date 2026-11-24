
import java.util.*;

public class LunchBell {

    public static int lunchBell(int n, int[][] corridors, int c, int[] students) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : corridors) {

            int a = e[0]; 
            int b = e[1]; 
            int t = e[2]; 

            adj.get(b).add(new int[]{a, t}); 
        }

        int[] dist = dijkstra(n, adj, c);

        int max = 0; 

        for (int i = 0; i < students.length; i++) {
            max = Math.max(max, dist[students[i]]); 
        }

        return max;
    }

    
    public static int[] dijkstra(int n, ArrayList<ArrayList<int[]>> adj, int src) {

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE); 

        dist[src] = 0;

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int u = curr[0]; 
            int d = curr[1]; 

            if (d > dist[u]) {
                continue;
            }

            for (int[] edge : adj.get(u)) {

                int v = edge[0];
                int wt = edge[1];

                if (d + wt < dist[v]) {

                    dist[v] = d + wt;

                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return dist; 
    }
}
