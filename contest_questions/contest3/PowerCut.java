
import java.util.*;

public class PowerCut {

    public static int neededGenerator(String[][] grid) {
        int needed = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (!grid[i][j].equals("#")) {

                    boolean[] check = dfs(grid, i, j);

                    if (!check[0] && check[1]) {
                        needed++;
                    }
                }
            }
        }

        return needed;
    }

    public static boolean[] dfs(String[][] grid, int m, int n) {

        int r = grid.length;
        int c = grid[0].length;

        boolean[] ans = new boolean[2];

        // Constraints
        if (m < 0 || m >= r || n < 0 || n >= c ||
            grid[m][n].equals("#")) {
            return ans;
        }

        boolean hasG = grid[m][n].equals("G");
        boolean hasL = grid[m][n].equals("L");

        // Mark visited
        grid[m][n] = "#";

        // Recursive calls
        boolean[] up = dfs(grid, m - 1, n);
        boolean[] down = dfs(grid, m + 1, n);
        boolean[] left = dfs(grid, m, n - 1);
        boolean[] right = dfs(grid, m, n + 1);

        // Combine results
        ans[0] = hasG || up[0] || down[0] || left[0] || right[0];

        ans[1] = hasL || up[1] || down[1] || left[1] || right[1];

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        String[][] grid = new String[r][c];

        for (int i = 0; i < r; i++) {
            String s = sc.next();

            for (int j = 0; j < c; j++) {
                grid[i][j] = String.valueOf(s.charAt(j));
            }
        }

        System.out.println(neededGenerator(grid));

        sc.close();
    }
}
