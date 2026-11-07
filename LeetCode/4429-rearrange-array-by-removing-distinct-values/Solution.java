class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] ans=new int[nums.length];
        int i=0;

        ArrayList<Integer> list=new ArrayList<>();
        for(int x:nums){
            list.add(x);
        }

        while(!list.isEmpty()){
            HashSet<Integer> st=new HashSet<>();
            for(int s=0;s<list.size();s++){
                st.add(list.get(s));
            }

            ArrayList<Integer> ar=new ArrayList<>(st);
            Collections.sort(ar);

            for(int r=0;r<ar.size();r++){
                ans[i]=ar.get(r);
                i++;
            }

            for(int r=0;r<ar.size();r++){
                list.remove(Integer.valueOf(ar.get(r)));
            }
        }
        return ans;
    }
}