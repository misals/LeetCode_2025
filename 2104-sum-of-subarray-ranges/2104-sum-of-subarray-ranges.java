class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long ans = 0;

        for (int i = 0; i < n; i++) {
            long mini = Integer.MAX_VALUE;
            long maxi = Integer.MIN_VALUE;

            for (int j = i; j < n; j++) {
                mini = Math.min(mini, nums[j]);
                maxi = Math.max(maxi, nums[j]);

                long val = maxi - mini;

                ans += val;
            }
        }

        return ans;
    }
}