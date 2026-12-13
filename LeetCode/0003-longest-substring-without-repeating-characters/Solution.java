class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        Set<Character> set = new HashSet<>();
        
        int ans = 0;
        while(right < s.length()) {
            char curr = s.charAt(right);
            
            while(set.contains(curr)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(curr);
            ans = Math.max(ans, right-left+1);
            right++;
        }
        return ans;
    }
}