class Solution {
    int[] dp;
    public int rob(int[] nums) {
        
        dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return robRecurssion(nums.length-1, nums);
    }

    int robRecurssion(int i, int[] nums) {

        if(i<0)
            return 0;

        if(dp[i]!=-1)
            return dp[i];
        dp[i] = Integer.max(nums[i]+robRecurssion(i-2, nums), robRecurssion(i-1, nums));
        return dp[i];
    }
}
