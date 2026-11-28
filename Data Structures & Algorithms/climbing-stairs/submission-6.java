class Solution {
    // int dp[];
    int nMinus1 = 2, nMinus2 = 1;
    int i=3;
    int sol = 0;
    public int climbStairs(int n) {
        /*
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
        */

        if(n==1)
            return 1;
        if(n==2)
            return 2;

        // int nMinus1 = 2, nMinus2 = 1;

        // int i=3;
        // int sol = 0;
        while(i<=n) {
            sol = nMinus1 + nMinus2;
            nMinus2 = nMinus1;
            nMinus1 = sol;
            i++;
        }

        return sol;
    }

    // int climbStairsDP(int n) {
    //     if(n<=0)
    //         return 0;
    //     if(dp[n]!= 0)
    //         return dp[n];

    //     dp[n] = climbStairsDP(n-1) + climbStairsDP(n-2);
    //     return dp[n];
    // }
}
