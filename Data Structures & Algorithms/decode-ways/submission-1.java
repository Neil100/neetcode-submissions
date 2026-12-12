class Solution {
    int l;
    int[] memo;
    public int numDecodings(String s) {
        l = s.length();
        memo = new int[l];
        Arrays.fill(memo, -1);
        return numDecodings(s, 0);
    }

    int numDecodings(String s, int i) {
        if(i>=l) {
            return 1;
        }

        if(memo[i]!=-1)
            return memo[i];

        int one = Integer.parseInt(s.substring(i, i+1));
        if(one==0) {
            memo[i] = 0;
            return 0;
        }
        int tempSol = 0;

        tempSol = numDecodings(s, i+1);

        if(i+1<l) {
            int two = Integer.parseInt(s.substring(i, i+2));    
            if(two/10 != 0 && two < 27) {
                tempSol = tempSol + numDecodings(s, i+2);
            }
        }
        memo[i] = tempSol;
        return tempSol;
    }
}
