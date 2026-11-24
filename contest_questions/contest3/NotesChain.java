public class NotesChain{
    public static void notsChain(int n, int m,int[][] student){
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: student){
            int a=e[0];
            int b=e[1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        boolean[] visited = new boolean[n + 1];
        ArrayList<Integer> connected=new ArrayList<>();
        dfs(1,adj,visited,connected);
        int s=connected.size();
        System.out.println(n-s);
        HashSet<Integer> st=new HashSet<>(connected);
        for(int i=1;i<=n;i++){
            if(!st.contains(i)){
                System.out.println(i);
            }
        }
    }
    public static void dfs(int start, ArrayList<ArrayList<Integer>> adj,boolean[] visited, ArrayList<Integer> connected){
        int n=adj.size();
        
        
        visited[start]=true;
        connected.add(start);
        for(int i: adj.get(start)){
            if(!visited[i]){
                // visited[i]=true;
                // connected.add(i);
                dfs(i,adj,visited,connected);

            }
        }
        
    }
    public static void main(String[] args){

    }
}