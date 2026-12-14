class Solution {
    public String reverseWords(String s) {
         ArrayList<String> ar=new ArrayList<>();
         String sub="";
         for(int i=0;i<s.length(); i++){
           
            if(s.charAt(i)==' '){
                if(!sub.isEmpty()){
                ar.add(sub);
                sub="";
                }
            }
            else{
                sub+=s.charAt(i);
            }
         }
         if(!sub.isEmpty()){
            ar.add(sub);
         }
         int n=ar.size();
         String[] ans=new String[n];
         for(int i=n-1, j=0;i>=0 && j<n;i-- , j++){
            ans[j]=ar.get(i);
         }
         return String.join(" ",ans);
    }
}