
import java.util.*;

public class AlternatingSeq {
    public static int lonSeq(int[] ar) {
        int n = ar.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int ans = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if ((Math.abs(ar[i]) > Math.abs(ar[j])) &&
                    ((ar[i] > 0 && ar[j] < 0) || (ar[i] < 0 && ar[j] > 0))) {

                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }

    public static void main(String args[]) {
        int[] arr = {1, 2, -2, -3, 5, -7, -8, 10};
        System.out.println(lonSeq(arr));
    }
}
