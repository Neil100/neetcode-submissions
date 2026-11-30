class Solution {
    private String s;
    private byte[][] memo; // 0 = not computed, 1 = palindrome, 2 = not a palindrome

    public String longestPalindrome(String s) {
        this.s = s;
        int n = s.length();
        memo = new byte[n][n];

        int start = 0, maxLen = 1;
        for (int i = 0; i < n; i++) {
            // try longest candidates first; stop once they can't beat maxLen
            for (int j = n - 1; j - i + 1 > maxLen; j--) {
                if (isPal(i, j)) {
                    start = i;
                    maxLen = j - i + 1;
                    break; // longest for this i found
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    private boolean isPal(int i, int j) {
        if (i >= j) return true;
        if (memo[i][j] != 0) return memo[i][j] == 1;

        boolean res = s.charAt(i) == s.charAt(j) && isPal(i + 1, j - 1);
        memo[i][j] = (byte) (res ? 1 : 2);
        return res;
    }
}