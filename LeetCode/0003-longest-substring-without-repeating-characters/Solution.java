class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0;
        int r=0;
        int longest=0;
        HashSet<Character> st=new HashSet<>();
        while(r<s.length()){
            if(!st.contains(s.charAt(r))){
                st.add(s.charAt(r));
                longest=Math.max(longest, r-l+1);
                r++;
            }
            else{
           
                st.remove(s.charAt(l));
                     l++;
            }
        }
        return longest;
    }
}