//The main part is to figure out how * will affect our string checking
//For * we can either go back index as a subsequence or we can simply skip it like not considering anything.
//Using Boolean instead of boolean is the main catch for writing memoization and tabulation, Boolean uses 3 values null,true, and false whereas the normal boolean only uses true and false.
//Its similar to all the other questions which we have done try to think of each characters and how will we compare and move the indices.
class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        for (int i = 1; i <= s.length(); i++) {
            dp[i][0] = false;
        }
        for (int j = 1; j <= p.length(); j++) {
            dp[0][j] = dp[0][j - 1] && p.charAt(j - 1) == '*';

            // I wrote this initially
            // if (p.charAt(j - 1) == '*') {
            //     dp[0][j] = true;
            // } else {
            //     dp[0][j] = false;
            // }
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '?') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
                } else {
                    dp[i][j] = false;
                }
            }
        }
        return dp[s.length()][p.length()];
    }
}



class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length()][p.length()];
        return check(s, p, s.length() - 1, p.length() - 1, dp);
    }

    private boolean check(String s, String p, int i, int j, Boolean[][] dp) {
        if (i == -1 && j == -1)
            return true;
        if (j == -1)
            return false;
        if (i == -1) {
            while (j != -1 && p.charAt(j) == '*') {
                j--;
            }
            return j == -1;
        }
        if (dp[i][j] != null)
            return dp[i][j];
        if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
            return dp[i][j] = check(s, p, i - 1, j - 1, dp);
        }
        if (p.charAt(j) == '*') {
            return dp[i][j] = check(s, p, i - 1, j, dp) || check(s, p, i, j - 1, dp);
        }
        return dp[i][j] = false;
    }
}
