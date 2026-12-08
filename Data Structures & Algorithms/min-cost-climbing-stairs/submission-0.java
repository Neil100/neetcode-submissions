class Solution {
    int sol = Integer.MAX_VALUE;
    int[] memo;
    public int minCostClimbingStairs(int[] cost) {
        memo = new int[cost.length];
        Arrays.fill(memo, -1);
        return Integer.min(minCost(0, cost), minCost(1, cost));
    }

    int minCost(int index, int[] cost) {
        if(index>=cost.length) {
            return 0;
        }
        
        if(memo[index]!=-1) {
            return memo[index];
        }
        memo[index] = Integer.min(cost[index]+minCost(index+1, cost), cost[index]+minCost(index+2, cost));

        return memo[index];
    }
}
