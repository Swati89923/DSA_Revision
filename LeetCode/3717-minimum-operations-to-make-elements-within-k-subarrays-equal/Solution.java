import java.util.*;

class Solution {

    TreeMap<Integer, Integer> left = new TreeMap<>();
    TreeMap<Integer, Integer> right = new TreeMap<>();

    int leftSize = 0, rightSize = 0;
    long leftSum = 0, rightSum = 0;

    void add(TreeMap<Integer, Integer> map, int val) {
        map.put(val, map.getOrDefault(val, 0) + 1);
    }

    void remove(TreeMap<Integer, Integer> map, int val) {
        if (map.get(val) == 1) {
            map.remove(val);
        } else {
            map.put(val, map.get(val) - 1);
        }
    }

    void rebalance() {

        while (leftSize > rightSize + 1) {

            int val = left.lastKey();

            remove(left, val);
            leftSize--;
            leftSum -= val;

            add(right, val);
            rightSize++;
            rightSum += val;
        }

        while (leftSize < rightSize) {

            int val = right.firstKey();

            remove(right, val);
            rightSize--;
            rightSum -= val;

            add(left, val);
            leftSize++;
            leftSum += val;
        }
    }

    void insert(int val) {

        if (left.isEmpty() || val <= left.lastKey()) {
            add(left, val);
            leftSize++;
            leftSum += val;
        } else {
            add(right, val);
            rightSize++;
            rightSum += val;
        }

        rebalance();
    }

    void erase(int val) {

        if (left.containsKey(val)) {
            remove(left, val);
            leftSize--;
            leftSum -= val;
        } else {
            remove(right, val);
            rightSize--;
            rightSum -= val;
        }

        rebalance();
    }

    long getCost() {

        long median = left.lastKey();

        return median * leftSize - leftSum
             + rightSum - median * rightSize;
    }

    public long minOperations(int[] nums, int x, int k) {

        int n = nums.length;

       

        long[] minOps = new long[n - x + 1];

        for (int i = 0; i < n; i++) {

            insert(nums[i]);

            if (i >= x) {
                erase(nums[i - x]);
            }

            if (i >= x - 1) {
                minOps[i - x + 1] = getCost();
            }
        }


        long INF = Long.MAX_VALUE / 2;

        long[][] dp = new long[n + 1][k + 1];

        for (long[] row : dp) {
            Arrays.fill(row, INF);
        }

        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j <= k; j++) {

    

                dp[i][j] = dp[i - 1][j];


                if (j > 0 && i >= x) {

                    dp[i][j] = Math.min(
                        dp[i][j],
                        dp[i - x][j - 1] + minOps[i - x]
                    );
                }
            }
        }

        return dp[n][k];
    }
}