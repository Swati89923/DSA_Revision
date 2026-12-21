class Solution {
    public int climbStairs(int n) {
        if (n<=1){
            return 1;
        }
        int[] dp=new int[n+1];
       
        Arrays.fill(dp,-1);
        dp[0]=1;
        dp[1]=1;
        if(dp[n] !=-1){
            return dp[n];
        }
        else{
        //  climbStairs(n-1)+climbStairs(n-2);
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        }
        return dp[n];
        
    }
}