class Solution {

    boolean[][] dp;
    boolean[][] isSet;
    int len;
    StringBuffer sb;
    StringBuffer sol;
    public String longestPalindrome(String s) {
        len = s.length();

        dp = new boolean[len][len];
        isSet = new boolean[len][len];
        sb = new StringBuffer(s);
        sol = new StringBuffer();
        findLongestPalindrome(0, len-1);
        return new String(sol);
    }

    boolean findLongestPalindrome(int st, int en) {
        if(st>=en) {
            if(en-st+1 > sol.length()) {
                    sol = new StringBuffer().append(sb, st, en+1);
            }
            return true;
        }
        boolean isPal = false;
        if(isSet[st][en]) {
            return dp[st][en];       
        }

        isPal = findLongestPalindrome(st+1, en-1);
        findLongestPalindrome(st, en-1);
        findLongestPalindrome(st+1, en);
        if(sb.charAt(st)==sb.charAt(en)) {
            // isPal = findLongestPalindrome(st+1, en-1);
            dp[st][en] = isPal;
            if(isPal) {
                if(en-st+1 > sol.length()) {
                    sol = new StringBuffer().append(sb, st, en+1);
                }
            }
        } else {
            isPal = false;
            dp[st][en] = isPal;
            // isPal = findLongestPalindrome(st+1, en-1);
            // findLongestPalindrome(st, en-1);
            // findLongestPalindrome(st+1, en);
        }
        isSet[st][en] = true;
        return dp[st][en];
    }
}
