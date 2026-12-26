class Solution {
    // Backward solution
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n+1];
        for(int i = n-1; i>=0; i--){
            dp[i] = Math.max(
                dp[Math.min(questions[i][1] + 1 + i, n)] + questions[i][0],
                dp[i+1])
                ;
        }
        return dp[0];
    }

    // forward solution
    /*
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n+1];
        for(int i = 0; i<n; i++){
            int acc = Math.min(questions[i][1] + 1 + i, n); 
            dp[acc] = Math.max(dp[acc], dp[i] + questions[i][0]);
            dp[i+1] = Math.max(dp[i+1], dp[i]);
        }
        return dp[n];
    }
    */
}