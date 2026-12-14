class Solution {
    // int[] dp;
    // public int rob(int[] nums) {
        
    //     dp = new int[nums.length];
    //     Arrays.fill(dp, -1);
    //     return robRecurssion(nums.length-1, nums);
    // }

    // int robRecurssion(int i, int[] nums) {

    //     if(i<0)
    //         return 0;

    //     if(dp[i]!=-1)
    //         return dp[i];
    //     dp[i] = Integer.max(nums[i]+robRecurssion(i-2, nums), robRecurssion(i-1, nums));
    //     return dp[i];
    // }

    public int rob(int[] nums) {
        int one, two;
        int l = nums.length;
        if(l==1) {
            return nums[0];
        }

        one = nums[0];
        two = nums[1];

        int i=2;
        int sol = Integer.MIN_VALUE;
        while(i<l) {

            int tempI = (nums[i] + one);
            int tempNoI = two;
            one = Integer.max(one, two);
            two = tempI;
            i++;
        }

        return Integer.max(one, two);
    }
}
