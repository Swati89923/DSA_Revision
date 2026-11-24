
import java.util.*;

public class NetwrkNight {

    public static long calHighEnergy(int initialEnergy, int i, int j, int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        visited[i][j] = true;

        return solve(initialEnergy, i, j, grid, pq, visited);
    }

    public static long solve(long initialEnergy, int i, int j, int[][] grid,
                             PriorityQueue<int[]> pq, boolean[][] visited) {

        int m = grid.length;
        int n = grid[0].length;

        long ans = initialEnergy;

        pq.offer(new int[]{grid[i][j], i, j});

        while (!pq.isEmpty()) {

            int[] curren = pq.poll();

            int s = curren[0];
            int p = curren[1];
            int q = curren[2];

            if (s >= ans) {
                break;
            }

            ans += s;

            // UP
            if (p - 1 >= 0 && !visited[p - 1][q]) {
                visited[p - 1][q] = true;
                pq.offer(new int[]{grid[p - 1][q], p - 1, q});
            }

            // DOWN
            if (p + 1 < m && !visited[p + 1][q]) {
                visited[p + 1][q] = true;
                pq.offer(new int[]{grid[p + 1][q], p + 1, q});
            }

            // LEFT
            if (q - 1 >= 0 && !visited[p][q - 1]) {
                visited[p][q - 1] = true;
                pq.offer(new int[]{grid[p][q - 1], p, q - 1});
            }

            // RIGHT
            if (q + 1 < n && !visited[p][q + 1]) {
                visited[p][q + 1] = true;
                pq.offer(new int[]{grid[p][q + 1], p, q + 1});
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();
        int initialEnergy = sc.nextInt();

        int sr = sc.nextInt() - 1;
        int scol = sc.nextInt() - 1;

        int[][] grid = new int[m][n];

        for (int x = 0; x < m; x++) {
            for (int y = 0; y < n; y++) {
                grid[x][y] = sc.nextInt();
            }
        }

        System.out.println(calHighEnergy(initialEnergy, sr, scol, grid));
    }
}
