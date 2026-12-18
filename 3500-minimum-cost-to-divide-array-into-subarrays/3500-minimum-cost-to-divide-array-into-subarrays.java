
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i] = minimum cost to divide suffix starting at i
        long[] dp = new long[n + 1];

        dp[n] = 0;

        // Process from right to left
        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            // Try every possible ending index
            for (int j = i; j < n; j++) {

                long numsSum = prefixNums[j + 1];

                long subarrayCost =
                    prefixCost[j + 1] - prefixCost[i];

                long extraCost =
                    (long) k * (prefixCost[n] - prefixCost[i]);

                long currentCost =
                    numsSum * subarrayCost
                    + extraCost
                    + dp[j + 1];

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }
}
