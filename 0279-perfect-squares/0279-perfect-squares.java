class Solution {
    // Math solution (no DP), based on two number theory results:
    //  - Lagrange's four-square theorem: every n >= 1 is a sum of at most 4 squares.
    //  - Legendre's three-square theorem: n needs exactly 4 squares
    //    if and only if n = 4^a * (8b + 7).
    // So the answer is always 1, 2, 3 or 4; we just test each case.
    // Time: O(sqrt(n)), Space: O(1).
    public int numSquares(int n) {
        // Case 1: n itself is a perfect square.
        if (isSquare(n)) return 1;

        // Remove factors of 4. This does not change the answer:
        // n is a sum of k squares  <=>  n / 4 is a sum of k squares.
        while (n % 4 == 0) n /= 4;

        // Case 4: Legendre's condition n = 4^a * (8b + 7).
        if (n % 8 == 7) return 4;

        // Case 2: try every square i*i; check if the rest is also a square.
        for (int i = 1; i * i <= n; i++) {
            if (isSquare(n - i * i)) return 2;
        }

        // Case 3: not 1, 2 or 4, so by the theorems it must be 3.
        return 3;
    }

    // Returns true if x is a perfect square.
    private boolean isSquare(int x) {
        int r = (int) Math.sqrt(x);
        return r * r == x;
    }

    // DP solution
    /*
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, 5);
        dp[0] = 0;
        for(int i =1; i<=n; i++){
            for(int j = 1; ; j++){
                int sq = j*j;
                if(j*j > i) break;
                dp[i] = Math.min(dp[i], dp[i - sq] + 1);
            }
        }
        return dp[n];
    }
    */
}