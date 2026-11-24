public class HackathonLeaderBoard{
    public static void hackathon(int n, int m, int[][] team){
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree=new int[n+1];
        for(int[] e: team){
            int a=e[0];
            int b=e[1];
            adj.get(a).add(b);
            indegree[b]++;
        }
       topoSort( indegree, adj,n);
    }
    public static void topoSort(int[] indegree, ArrayList<ArrayList<Integer>> adj,int n){
        Queue<Integer> q=new LinkedList<>();
        for(int i=1;i<=n;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }

        int count=0;
        boolean multiple=false;
        while(!q.isEmpty()){
            if(q.size()>1){
                multiple=true;
                
            }
            int node=q.poll();
            count++;

            for(int i: adj.get(node)){
                indegree[i]--;

                if(indegree[i]==0){
                    q.add(i);
                }
            } 
        }
        // CHANGE 5: Proper result checking
        if (count < n) {
            System.out.println("INVALID");
        }
        else if (multiple) {
            System.out.println("MULTIPLE");
        }
        else {
            System.out.println("UNIQUE");
        }
    }

    public static void main(String[] args){

    }
}