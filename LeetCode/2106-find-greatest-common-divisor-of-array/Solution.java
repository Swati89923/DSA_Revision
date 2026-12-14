class Solution {
    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        int min=nums[0];
        int max=nums[nums.length-1];
        return gcd(max,min);

    }
    public static int gcd(int n,int l){
         if(l==0){
            return n;
         }
         else{
            return gcd(l,n%l);
         }
    }
}