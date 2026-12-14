class Solution {
    public int countPyramids(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        return count(grid,false)+count(grid, true);
    }

    public static int count(int[][] grid, boolean inverse){
        int m=grid.length;
        int n=grid[0].length;
        int[][] dp = new int[m][n];
        int ans=0;

        for(int k=0; k<m; k++){
            int i= inverse ?k: m-1-k;

            for(int j=0; j<n; j++){

                if(grid[i][j] ==1){
                    int min=0;

                    if(inverse && i>0 && j>0 && j<n-1){
                        min=Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i-1][j+1]));
                    }

                    else if(!inverse && i<m-1 && j>0 && j<n-1){
                        min=Math.min(dp[i+1][j-1],Math.min(dp[i+1][j],dp[i+1][j+1]));
                    }
                    dp[i][j]=1+min;
                    ans+= dp[i][j] -1;
                }
            }
        }
        return ans; 
    }
}