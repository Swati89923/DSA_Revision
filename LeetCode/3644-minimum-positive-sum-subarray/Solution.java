class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        ArrayList<ArrayList<Integer>> sumArray=new ArrayList<>();
        int ans=-1;
        int[] arr=new int[r-l+1];
        for(int k=0;k<arr.length;k++){
            int len= l+k;
         for(int i=0;i<=nums.size()-len;i++){
            ArrayList<Integer> temp=new ArrayList<>();
            for(int j=i;j<i+len;j++){
                temp.add(nums.get(j));
            }
            sumArray.add(temp);
        }
        }
        int n=sumArray.size();
        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<sumArray.size();i++){
            int sum=0;
            for(int j=0;j<sumArray.get(i).size();j++){
                sum+=sumArray.get(i).get(j);
            }
            if(sum>0){
                ar.add(sum);
            }
        }
        if(ar.isEmpty()){
            return -1;
        }
        else{
          int min=Integer.MAX_VALUE;
          for(int i=0;i<ar.size();i++){
            min=Math.min(ar.get(i),min);
          }
          return min;
        }
    }
}