class Solution {
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            return 1.0 / fastPow(x, -N);
        }
        return fastPow(x, N);
    }
    private double fastPow(double x, long n) {
        double ans = 1.0;
        double currentProduct = x;
        
        while (n > 0) {
            if ((n % 2) == 1) {
                ans = ans * currentProduct;
            }
            currentProduct = currentProduct * currentProduct;
            n /= 2;
        }
        
        return ans;
    }
}