class Solution {
    public String replaceDigits(String s) {
        StringBuilder st =new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int x=s.charAt(i)-'0';
                st.append((char)(s.charAt(i-1)+x));
            }
            else{
                st.append(s.charAt(i));
            }
        }
        return st.toString();
    }
}