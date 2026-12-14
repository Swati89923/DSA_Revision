class Solution {
    public int maxProduct(int n) {
        int n1 = 0;
        int n2 = 0;

        while(n > 0) {
            int num = n%10;
            if(num > n1) {
                n2 = n1;
                n1 = num;
            } else if(num > n2) {
                n2 = num;
            }
            n = n / 10;
        }
        return n1*n2;
    }
}