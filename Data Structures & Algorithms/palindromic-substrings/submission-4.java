class Solution {
    byte[][] memo;
    int n;
    int count = 0;
    public int countSubstrings(String s) {
        n = s.length();
        memo = new byte[n][n];

        for(int i=n-1; i>-1; i--) {
            for(int j=i; j<n; j++) {
                if(isPalindrome(s, i, j)) {
                    memo[i][j] = 1;
                    count++;
                }
            }
        }

        return count;
    }

    boolean isPalindrome(String st, int s, int e) {
        if(s>=e) {
            return true;
        }
        if(memo[s][e]!=0)
            return memo[s][e]==1;

        if(st.charAt(s)==st.charAt(e)) {
            if(isPalindrome(st, s+1, e-1)) {
                memo[s][e] = 1;
            } else {
                memo[s][e] = -1;
            }
        } else {
            memo[s][e] = -1;
        }
        return memo[s][e]==1;
    }
}
