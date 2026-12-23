class Solution {

    int[] dp;

    public int coinChange(int[] coins, int amount) {

        dp = new int[amount + 1];

        for(int i = 0; i <= amount; i++){
            dp[i] = -2;  // not calculated
        }

        return solve(coins, amount);
    }

    public int solve(int[] coins, int amount){

        if(amount == 0) return 0;
        if(amount < 0) return -1;

        if(dp[amount] != -2) return dp[amount];

        int ans = Integer.MAX_VALUE;

        for(int i = 0; i < coins.length; i++){
            int res = solve(coins, amount - coins[i]);

            if(res != -1){
                ans = Math.min(ans, res + 1);
            }
        }

        dp[amount] = (ans == Integer.MAX_VALUE) ? -1 : ans;

        return dp[amount];
    }
}