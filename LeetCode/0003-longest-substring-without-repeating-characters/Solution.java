class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0, right = 0;
        int max_len = 0;
        Set<Character> set = new HashSet<>();
        while(right < n){
            char ch = s.charAt(right);
            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            max_len = Math.max(max_len, right - left + 1);
            right++;
        }
        return max_len;
    }
}