class Solution {
    int[] dp;
    int[] num;
    public int rob(int[] nums) {
        dp = new int[nums.length];

        int n = nums.length;
        num = nums;
        Arrays.fill(dp, -1);

        if(n==1) {
            return nums[0];
        }

        if(n==2) {
            return Integer.max(nums[0], nums[1]);
        }

        int x = robDPNo1(n-3);

        Arrays.fill(dp, -1);
        int y = robDP(n-2);

        return Integer.max(nums[n-1] + x, y);
    }

    int robDPNo1(int i) {
        if(i<=0)
            return 0;
        
        if(dp[i]!=-1) {
            return dp[i];
        }

        dp[i] = Integer.max(num[i] + robDPNo1(i-2), robDPNo1(i-1));
        return dp[i];
    }

    int robDP(int i) {
        if(i<0)
            return 0;

        if(dp[i]!=-1) {
            return dp[i];
        }

        dp[i] = Integer.max(num[i] + robDP(i-2), robDP(i-1));

        return dp[i];
    }
}
