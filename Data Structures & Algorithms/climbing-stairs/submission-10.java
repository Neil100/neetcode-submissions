class Solution {
    // int[] memo;
    int one=1, two=2;
    int counter=2;
    int temp;
    public int climbStairs(int n) {

        if(n==1)
            return one;
        
        if(n==2)
            return two;
        while(counter++ < n) {
            temp = one + two;
            one = two;
            two = temp;
        }

        return two;
    }

    // int climb(int n) {
    //     if(n<=0)
    //         return 0;

    //     if(memo[n]!=0)
    //         return memo[n];
    //     if(n==1)
    //         return 1;
    //     if(n==2)
    //         return 2;
    //     return memo[n] = climb(n-1) + climb(n-2);
    // }
}
