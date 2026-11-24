import java.util.*;
public class HValue{
    public static int hval(int[] nums){
        Arrays.sort(nums);
        
        int l=0;
        int r=nums.length;
        while(l<r){
            int mid=l+(r-l)/2;
            if(nums.length-mid <=nums[mid]){
                r=mid;
            }
            else{
                l=mid+1;
            }
        } 
        return nums.length-l;
    }
    public static void main(String[] args){
        int[] ar={4,4,4,4,4};
        System.out.println(hval(ar));
    }
}