class Solution {
    int dp[];
    public int climbStairs(int n) {
        dp = new int[n+1];
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        if(n==2)
            return 2;
        dp[1] = 1;
        dp[2] = 2;
        return climbStairsDP(n);
    }

    int climbStairsDP(int n) {
        if(n<=0)
            return 0;
        if(dp[n]!= 0)
            return dp[n];

        dp[n] = climbStairsDP(n-1) + climbStairsDP(n-2);
        return dp[n];
    }
}
