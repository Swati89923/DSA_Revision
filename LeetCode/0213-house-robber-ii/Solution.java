class Solution {
    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
          return Math.max(leftRob(nums),rightRob(nums));
    }
    public int leftRob(int[] nums){
        if(nums.length==0){
            return 0;
        }
        if(nums.length==1){
            return nums[0];
        }
        if(nums.length==2){
            return Math.max(nums[0],nums[1]);
        }
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
  
        for(int i=2;i<nums.length;i++){
            int take=nums[i]+dp[i-2];
            int notTake=dp[i-1];

            dp[i]=Math.max(take,notTake);
        }
        return dp[nums.length-2];
    }

    public int rightRob(int[] nums){
        if(nums.length == 0){
            return 0;
        }
        if(nums.length==1){
            return nums[0];
        }
        if(nums.length==2){
            return Math.max(nums[0],nums[1]);
        }
        int[] dp=new int[nums.length];
        dp[nums.length-1]=nums[nums.length-1];
        dp[nums.length-2]=Math.max(nums[nums.length-1],nums[nums.length-2]);
        for(int i=nums.length-3;i>=1;i--){
            int take=nums[i]+dp[i+2];
            int notTake=dp[i+1];

            dp[i]=Math.max(take,notTake);
        }
        return dp[1];

    }
}