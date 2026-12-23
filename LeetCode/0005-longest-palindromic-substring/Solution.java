class Solution {
    public String longestPalindrome(String s) {
       String ans="";

       for(int i=0; i<s.length();i++){
        int l=i;
        int r=i;

       while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
        l--;
        r++;
       }
       String currenAns= s.substring(l+1,r);

       if(currenAns.length()> ans.length()){
        ans=currenAns;
       }

       l=i;
       r=i+1;

       while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
        l--;
        r++;
       }
       currenAns = s.substring(l+1,r);

       if(currenAns.length()> ans.length()){
        ans=currenAns;
       }
       }
       return ans;
    }
}