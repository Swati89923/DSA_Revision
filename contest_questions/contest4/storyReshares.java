public class storyReshare{

    public static int stryShr(int n, int s, int[][] students){
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: students){
            int a=e[0];
            int b=e[1];
            adj.get(b).add(a);
        }
        if(adj.get(s).size()==0){
            return 0;
        }
        Queue<Integer> q=new LinkedList<>();
        boolean[] visited=new boolean[n+1];
        q.offer(s);
        visited[s]=true;
        while(!q.isEmpty()){
            int curren=q.poll();
            for(int i: adj.get(curren)){
                if(!visited[i]){
                visited[i]=true;
                q.offer(i);
                }
            }
        }
        int count=0;
        for(int i=1;i<visited.length;i++){
            if(visited[i] && i!=s) {
                  count++;
            }
        }
        return count;
    }
    public static void main(String[] args){

    }
}