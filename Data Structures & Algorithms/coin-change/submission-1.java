class Solution {
    int[] memo;
    int l;
    public int coinChange(int[] coins, int amount) {
        l = coins.length;
        memo = new int[amount+1];
        Arrays.fill(memo, -1);
        memo[0] = 0;

        int sol = change(coins, amount);
        return sol != Integer.MAX_VALUE ? sol : -1;
    }

    int change(int[] coins, int amount) {
        if(amount==0) {
            return 0;
        }

        if(amount<0) {
            return Integer.MAX_VALUE-1;
        }

        if(memo[amount]!= -1)
            return memo[amount];

        int tempSol = Integer.MAX_VALUE;
        for(int i=0; i<l; i++) {
            int tempChange = change(coins, amount-coins[i]);
            
            if(tempChange != Integer.MAX_VALUE)
                tempSol = Integer.min(tempSol, 1+change(coins, amount-coins[i]));
        }

        memo[amount] = tempSol;
        return tempSol;
    }
}
