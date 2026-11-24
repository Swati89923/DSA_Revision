import java.util.*;
public class FestFoodTrail{
    
    public static int festfood(int[] taste, int[][] paths, int n){
        int[] dist=new int[n+1];
        
        Arrays.fill(dist,Integer.MIN_VALUE);
        dist[1]=taste[0];
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: paths){
            int a=e[0];
            int b=e[1];
            adj.get(a).add(b);
        }
        
        for(int u=1; u<=n; u++){
            if(dist[u]==Integer.MIN_VALUE){
                continue;
            }

            for(int v: adj.get(u)){
                if(dist[u]+ taste[v-1]>dist[v]){
                    dist[v]=dist[u]+taste[v-1];
                }
            }
        }

        int max=Integer.MIN_VALUE;
        for(int i=0;i<=n; i++){
            max=Math.max(max,dist[i]);
        }
        return max;
    }
      public static void main(String[] args) {

        int n = 5;
        int[] taste = {3, 2, 10, 1, 4};

        int[][] paths = {
            {2, 3},
            {1, 2},
            {3, 5},
            {1, 3},
            {2, 4}
        };

        System.out.println(festfood(taste, paths, n));
    }
}