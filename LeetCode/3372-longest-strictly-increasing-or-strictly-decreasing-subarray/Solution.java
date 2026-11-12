class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        
        // longest inc subarr
        int l=0;
        int r=1;
        int count=1;
        int maxCount=1;
        while(r<nums.length){
            if(nums[l]<nums[r]){
                count++;
            }
            else{
               count=1;
            }
            maxCount=Math.max(count,maxCount);
            l++;
            r++;
        }
       // longest dec subarray
        int left=0;
        int right=1;
        int ct=1;
        int mct=1;
        while(right<nums.length){
            if(nums[left]>nums[right]){
                ct++;
            }
            else{
                ct=1;
            }
            mct=Math.max(ct,mct);
            left++;
            right++;
        }

        return Math.max(maxCount,mct);
    }

}