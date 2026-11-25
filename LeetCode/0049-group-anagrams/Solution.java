class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res=new ArrayList<>();
        HashMap<String, List<String>> mp=new HashMap<>();

        for(String s: strs){
            char[] s_=s.toCharArray();
            Arrays.sort(s_);
            String k=new String(s_);
            if(mp.containsKey(k)){
                mp.get(k).add(s);
            }
            else{
                mp.put(k,new ArrayList<>());
                mp.get(k).add(s);
            }
        }
        for(List<String> m: mp.values()){
            res.add(m);
        }
        return res;
    }
}