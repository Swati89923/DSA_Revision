
import java.util.*;

public class DontForwardIt {

    public static int dontFwdIt(int[][] graph, int n, int m,int s,  String kindness) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) { 
            int a = graph[i][0];
            int b = graph[i][1]; 

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] visited = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();

        q.offer(s); 
        visited[s] = true; 

        int count = 1;

        while (!q.isEmpty()) {
            int curren = q.poll();

            
            if (kindness.charAt(curren - 1) == '1') {
                continue;
            }

            for (int i : adj.get(curren)) {

                if (!visited[i]) { 
                    count++;
                    visited[i] = true;
                    q.offer(i);
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 7, m = 6, s = 1;
        String kindness = "0010000";

        int[][] graph = {
            {1, 2},
            {1, 3},
            {2, 4},
            {3, 5},
            {5, 6},
            {6, 7}
        };

        System.out.println(dontFwdIt(graph, n, m,1, kindness));
    }
}
