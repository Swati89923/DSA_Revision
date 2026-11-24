public class isSubsequence{
    public static boolean isSubseq(String s, String t){
        if(s.length()>t.length()){
            return false;
        }
        int l=0;
        for(int i=0;i<t.length();i++){
             if(l<s.length() && s.charAt(l) == t.charAt(i)){
                    l++;
                }     
            
        }
        if(l==s.length()){
            return true;
        }
        else{
            return false;
        }
    }
        public static void main(String[] args){
            String s="abc";
            String t="ahbgdc";
            System.out.println(isSubseq(s,t));
        }
    }
