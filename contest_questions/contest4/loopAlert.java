public class loopAlert{
    public static int loopAlt(int n, int[][] roads){
         int[] parent=new int[n+1];
         for(int i=0;i<=n;i++){
            parent[i]=i;
         }
         int count=0;
         for(int[] e: roads){
            int a=e[0];
            int b=e[1];
            count++;
            if(find(a,parent)==find(b,parent)){
                return count;
            }
            union(a,b,parent);
         }
         return -1;
    }
    public static int find(int i,int[] parent){
        if(i==parent[i]){
            return parent[i];
        }
        return parent[i]=find(parent[i],parent);
    }
    public static void union(int u, int v, int[] parent){
        int parent_u= find(u,parent);
        int parent_v=find(v,parent);
        if(parent_u !=parent_v){
            parent[parent_u]=parent_v;
        }
    }
    public static void main(String[] args){

    }
}