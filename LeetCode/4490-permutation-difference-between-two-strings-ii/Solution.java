class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character, List<Integer>> s_map=new HashMap<>();
        HashMap<Character, List<Integer>> t_map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(!s_map.containsKey(s.charAt(i))){
                s_map.put(s.charAt(i), new ArrayList<>());
                s_map.get(s.charAt(i)).add(i);
            }
            else{
                 s_map.get(s.charAt(i)).add(i);
            }
        }
          for(int i=0;i<t.length();i++){
            if(!t_map.containsKey(t.charAt(i))){
                t_map.put(t.charAt(i), new ArrayList<>());
                t_map.get(t.charAt(i)).add(i);
            }
            else{
                t_map.get(t.charAt(i)).add(i);
            }
        }
        long ans=0;
        for(char ch : s_map.keySet()){
            long cost=0;
            for(int j=0;j<s_map.get(ch).size();j++){
                cost+=Math.abs(s_map.get(ch).get(j)- t_map.get(ch).get(j));
            }
            ans+=cost;
        }
        return ans;
    }
}
