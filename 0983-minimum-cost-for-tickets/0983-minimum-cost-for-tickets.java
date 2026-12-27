class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int n = days[days.length-1];
        int limit = n+1;
        int[] dp = new int[n+2];
        int j = days.length-1;
        for(int i = n; i>=0; i--){
            if(j<0) return dp[i+1];
            if(i == days[j]){
                j--;
                dp[i] = Math.min(
                    dp[i+1] + costs[0],
                    Math.min(
                        dp[Math.min(i+7, limit)] + costs[1],
                        dp[Math.min(i+30, limit)] + costs[2]
                    )
                );
            }
            else dp[i] = dp[i+1];
        }
        return dp[0];
    }
}