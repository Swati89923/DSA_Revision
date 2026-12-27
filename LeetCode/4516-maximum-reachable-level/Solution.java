class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
       int ans=x;
       int time=0;

        while(time<= t && ans<100){
            if(ans < 70){
                if(time+fastRate > t) break;
                time+=fastRate;
            }
            else{
                if(time+slowRate>t) break;
                time+=slowRate;
            }
            ans++;
        }
        return ans;
    }
}