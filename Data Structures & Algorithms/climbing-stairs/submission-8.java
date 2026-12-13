class Solution {
    int[] memo;
    public int climbStairs(int n) {

        memo = new int[n+1];
        return climb(n);
    }

    int climb(int n) {
        if(n<=0)
            return 0;

        if(memo[n]!=0)
            return memo[n];
        if(n==1)
            return 1;
        if(n==2)
            return 2;
        return memo[n] = climb(n-1) + climb(n-2);
    }
}
