class Solution {
    public int MOD = 1000000007;

    public int countValidStrings(int n, int k) {
        long ans = 1;

        for (int i = 0; i < n; i++) {
            if (i < k) {
                ans = (ans * 26) % MOD;
            } else {
                ans = (ans * 25) % MOD;
            }
        }

        return (int)ans;
    }
}