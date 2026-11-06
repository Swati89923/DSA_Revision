class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
     Arrays.sort(logs,(a,b)->a[1]-b[1]);
     int[][] q=new int[queries.length][2];
     for(int i=0;i<queries.length;i++){
        q[i][0]=queries[i];
        q[i][1]=i;
     }
     Arrays.sort(q,(a,b)->(a[0]-b[0]));
     int[] arr=new int[queries.length];
     HashMap<Integer,Integer> mp=new HashMap<>();
     int l=0;
     int r=0;
     for(int i=0;i<q.length;i++){
        int start=q[i][0]-x;
        int end=q[i][0];

        while(r<logs.length && logs[r][1]<=end){
            mp.put(logs[r][0],mp.getOrDefault(logs[r][0],0)+1);
            r++;
        }
        while(l<r && logs[l][1]<start){
            mp.put(logs[l][0],mp.get(logs[l][0])-1);

            if(mp.get(logs[l][0])==0){
                mp.remove(logs[l][0]);
            }
            l++;
        }
        arr[q[i][1]]=n-mp.size();
     }
     return arr;
    }
}