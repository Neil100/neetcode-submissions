class Solution {
    int l;
    int[] memo;
    public int numDecodings(String s) {
        l = s.length();
        StringBuffer sb = new StringBuffer(s);
        memo = new int[l];
        Arrays.fill(memo, -1);
        return numDecodings(sb, 0);
    }

    int numDecodings(StringBuffer sb, int i) {
        if(i>=l) {
            return 1;
        }

        if(memo[i]!=-1)
            return memo[i];

        int one = Integer.parseInt(sb.substring(i, i+1));
        if(one==0) {
            memo[i] = 0;
            return 0;
        }
        int tempSol = 0;

        tempSol = numDecodings(sb, i+1);

        if(i+1<l) {
            int two = Integer.parseInt(sb.substring(i, i+2));    
            if(two/10 != 0 && two < 27) {
                tempSol = tempSol + numDecodings(sb, i+2);
            }
        }
        memo[i] = tempSol;
        return tempSol;
    }
}
