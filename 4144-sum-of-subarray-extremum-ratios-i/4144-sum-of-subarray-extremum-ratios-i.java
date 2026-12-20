class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;

        for (int i = 0; i < n; i++) {
            double mini = Double.MAX_VALUE;
            double maxi = Double.MIN_VALUE;

            for (int j = i; j < n; j++) {
                mini = Math.min(mini, (double)nums[j]);
                maxi = Math.max(maxi, (double)nums[j]);

                ans += (maxi / mini);
            }
        }

        return ans;
    }
}