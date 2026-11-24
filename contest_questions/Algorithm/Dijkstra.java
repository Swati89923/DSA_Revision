public class Dijkstra{
    
    public static int[] dijkstra(int[][] ar,int n,int src){
            int[] dist=new int[n+1];
            Arrays.fill(dist,Integer.MAX_VALUE);
            dist[src]=0;
            ArrayList<ArrayList<int[]>> adj= new ArrayList<>();
            for(int i=0;i<=n;i++){
                adj.add(new ArrayList<>());
            }
            for(int[] e:ar){
                int a=e[0];
                int b=e[1];
                int c=e[2];
                adj.get(a).add(new int[]{b,c});
            }
            PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
            pq.offer(new int[]{src,0});
            
            while(!pq.isEmpty()){
                int[] curren=pq.poll();
                int node=curren[0];
                int d=curren[1];

                if(d>dist[node]){
                    continue;
                }
                for(int[] edges : adj.get(node)){
                    int adjnode=edges[0];
                    int adjcost=edges[1];
                    if(adjcost+dist[node]<dist[adjnode]){
                        dist[adjnode]=adjcost+dist[node];
                        pq.offer(new int[]{adjnode,dist[adjnode]});
                    }
                }
                return dist;
            }
    }
    public static void main(String[] args){

    }
}