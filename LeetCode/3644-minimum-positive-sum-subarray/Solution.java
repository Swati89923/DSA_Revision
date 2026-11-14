class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        
        int n = nums.size();
        int[] preSum = new int[n + 1];

        for(int i = 0; i < n; i++) {
            preSum[i+1] = preSum[i] + nums.get(i);
        }
        return IntStream.rangeClosed(l,r).flatMap(k -> IntStream.range(0,preSum.length - k).map(i -> preSum[i+k] - preSum[i])).filter(s -> s > 0).min().orElse(-1);
    }
}