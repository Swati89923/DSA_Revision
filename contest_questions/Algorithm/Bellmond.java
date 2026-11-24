
import java.util.*;

public class Bellmond {

    public static int[] bellmond(int[][] graph, int n, int src) {

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : graph) {
            int a = e[0];
            int b = e[1];
            int c = e[2];

            adj.get(a).add(new int[]{b, c});
        }

        // Step 1: Relax edges n-1 times
        for (int i = 0; i < n - 1; i++) { // CHANGE: n-1 iterations

            for (int u = 0; u <= n; u++) {

                for (int[] curren : adj.get(u)) {

                    int v = curren[0];
                    int adjcost = curren[1];

                    if (dist[u] != Integer.MAX_VALUE &&
                        dist[u] + adjcost < dist[v]) {

                        dist[v] = dist[u] + adjcost;
                    }
                }
            }
        }

        // Step 2: Negative cycle detection
        for (int u = 0; u <= n; u++) { // CHANGE: separate loop

            for (int[] curren : adj.get(u)) {

                int v = curren[0];
                int adjcost = curren[1];

                if (dist[u] != Integer.MAX_VALUE &&
                    dist[u] + adjcost < dist[v]) {

                    System.out.println("Negative cycle exists");
                    return null;
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {

    }
}
