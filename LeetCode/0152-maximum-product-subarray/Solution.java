class Solution {
    public int maxProduct(int[] nums) {
        
        int max_mul=Integer.MIN_VALUE;
        for(int i =0; i<nums.length; i++){
            int mul=1;
            for (int j =i; j<nums.length; j++){
                mul *= nums[j];
                if (mul>max_mul){
                    max_mul=mul;
                }
            }
        }
        return max_mul;
    }
}