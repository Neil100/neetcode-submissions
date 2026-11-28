class Solution {
    public int rob(int[] nums) {
        int sol = 0;
        int current = 0;
        if(nums.length < 2) {
            return nums[0];
        }

        if(nums.length == 2) {
            return Integer.max(nums[0], nums[1]);
        }

        int i=2, hMinusOne = nums[1], hMinusTwo = nums[0];

        while(i<nums.length) {
            current = Integer.max((nums[i] + hMinusTwo), hMinusOne);
            
            sol = Integer.max(sol, current);

            hMinusTwo = Integer.max(hMinusOne, hMinusTwo);
            hMinusOne = current;
            i++;
        }

        return sol;
    }
}
