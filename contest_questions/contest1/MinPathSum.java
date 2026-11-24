
import java.util.*;

public class MinPathSum {

    public int minPathSum(int[][] grid, int x, int y) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(grid, x, y, dp);
    }

    public int solve(int[][] grid, int x, int y, int[][] dp) {

        int m = grid.length;
        int n = grid[0].length;

        if (x >= m || y >= n) {
            return Integer.MAX_VALUE;
        }

        if (x == m-1 && y == n-1) {
            return grid[x][y];
        }

        if (dp[x][y] != -1) {
            return dp[x][y];
        }

        int rightTake = solve(grid, x, y+1, dp);
        int downTake = solve(grid, x+1, y, dp);

        dp[x][y] = grid[x][y] + Math.min(rightTake, downTake);

        return dp[x][y];
    }
}
