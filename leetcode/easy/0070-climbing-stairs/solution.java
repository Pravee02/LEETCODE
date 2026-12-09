class Solution {
    public int climbStairs(int n) {
        
        // if(n <= 1)
        // {
        //     return 1;
        // }
        // int prev = climbStairs(n-1);
        // int beforePrv = climbStairs(n-2);
        // int result = prev + beforePrv;
        // return result;

    //     if (n < 0) {
    //     return 0;
    // }
    // if (n <= 1) {
    //     return 1;
    // }
    // int[] dp = new int[n + 1];          // dp[i] = ways to reach step i
    // dp[0] = 1;
    // dp[1] = 1;
    // for (int i = 2; i <= n; i++) {
    //     dp[i] = dp[i - 1] + dp[i - 2];
    // }
    // int ways = dp[n];
    // return ways;


    if(n <= 1)
    {
        return 1;
    }
    int prev1 = 2;
    int prev2 = 1;
    for(int i = 3; i <= n; i++)
    {
        int current = prev1 + prev2;
        prev2 = prev1;
        prev1 = current;
        
    }
    return prev1;
    }
}