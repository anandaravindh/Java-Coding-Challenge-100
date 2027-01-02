class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m < n) return 0;

        // Use double/long during DP if needed, though constraints say final fits in 32-bit int;
        // using long avoids intermediate overflow in some edge cases.
        long[] dp = new long[n + 1];
        dp[n] = 1;

        for (int i = m - 1; i >= 0; i--) {
            long prev = dp[n]; // dp[i + 1][n]
            for (int j = n - 1; j >= 0; j--) {
                long temp = dp[j]; // save dp[i + 1][j]
                if (s.charAt(i) == t.charAt(j)) {
                    dp[j] = dp[j] + prev; // match + skip
                }
                prev = temp;
            }
        }

        return (int) dp[0];
    }
}