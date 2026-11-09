class Solution {
    public int lengthOfLastWord(String s) {
        int count=0;
        String[] arr= s.trim().split("");
        for(int i=arr.length-1;i>=0;i--){
            
            if(arr[i].equals(" ")){
                break;
            }
            count++;
        }
        return count;
    }
}