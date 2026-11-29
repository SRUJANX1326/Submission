class Solution {
    String one, two;
    int m, n;
    int[][] dp;
    ArrayList<String> result = new ArrayList();

    public void dp_table() {
        m = one.length();
        n = two.length();
        dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (one.charAt(i - 1) == two.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + one.charAt(i-1);
                else
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
            }
        }
    }
    public int minimumDeleteSum(String s1, String s2) {
        one = s1;
        two = s2;
        dp_table();
        int total=0;
        for(char x: one.toCharArray()) total+=x;
        for(char x: two.toCharArray()) total+=x;
        return total-2*dp[m][n];
    }
}
