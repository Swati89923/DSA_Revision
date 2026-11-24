import java.util.*;
public class HigherLower{
    public static int[] guessingCount(int q,int[][] ar){
        int[] ans=new int[q];
        for(int i=0;i<q;i++){
            int h=ar[i][0];
            int target=ar[i][1];
            ans[i]=binarySearch(1,h,target);
        }        
        return ans;
    }
    public static int binarySearch(int l,int h,int target ){
        int count=0;
        while(l<=h){
            int mid=l+(h-l)/2;
            count++;
            if(mid==target){
                return count;
            }
            else if(mid>target){
              h=mid-1;
            }
            else{
               l=mid+1;
            }

        }
        return count;
    }
    public static void main(String[] args){
           int[][] ar= {{10,7},{10,5},{10,1},{10,10}};
           int q=4;
           System.out.println(Arrays.toString(guessingCount(q,ar)));
    }
}