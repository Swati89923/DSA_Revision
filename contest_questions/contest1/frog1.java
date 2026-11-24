public class frog1{

    public static int frog(int[] path){
        int n=path.length;
        int[] dp=new int[n];
       dp[0]=0;
       for(int i=1;i<path.length;i++){
         int oneStep= dp[i-1]+Math.abs(path[i]-path[i-1]);

         int twoStep=Integer.MAX_VALUE;
         if(i>1){
            twoStep=dp[i-2]+Math.abs(path[i]-path[i-2]);
         }
         dp[i]=Math.min(oneStep,twoStep);
       }
       return dp[n-1];
    }
    public static void main(String[] args){
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int[] path=new int[n];
        // for(int i=0;i<n;i++){
        //     path[i]=sc.nextInt();
        // }
        int[] path={1,2,45,6,4};
        System.out.println(frog(path));
    }
}