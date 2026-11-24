public class Vacation{
    public static int vacnMax(int[][] points){
          int m=points.length;
          int n=points[0].length;
          int[][] dp=new int[m][n];
          dp[0][0] = points[0][0];
          dp[0][1] = points[0][1];
          dp[0][2] = points[0][2];
          for(int i=1;i<points.length;i++){
            dp[i][0]= dp[i][0]+Math.max(dp[i-1][1],dp[i-1][2]);
            dp[i][1]= dp[i][1]+Math.max(dp[i-1][0],dp[i-1][2]);
            dp[i][2]= dp[i][2]+Math.max(dp[i-1][1],dp[i-1][0]);
         }
         return Math.max(dp[m-1][0],Math.max(dp[m-1][1],dp[m-1][2])); 
    }
    public static void main(String[] args){

    }
}.






















