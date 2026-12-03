//We can buy and sell stock any number of times.
//The value should be non overlapping which means once you buy you need to sell it to buy the next value
//We are using 0,1 value to denot buy and sell - when we buy we do -prices[i] because money gets deducted and when we sell we do +prices[i] because we are selling the stock

//Space optimized
class Solution {
    public int maxProfit(int[] prices) {
        int[] dp = new int[2];
        int[] curr = new int[2];
        dp[0] = dp[1] = 0;
        for (int i = prices.length - 1; i >= 0; i--) {
            for (int j = 0; j < 2; j++) {
                int take = 0;
                int not_take = 0;
                if (j == 0) {
                    take = -prices[i] + dp[1];
                    not_take = dp[0];
                } else {
                    take = prices[i] + dp[0];
                    not_take = dp[1];
                }
                curr[j] = Math.max(take, not_take);
            }
            dp = curr.clone();
        }
        return dp[0];
    }
}

//Tabulation
class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length + 1][2];
        dp[prices.length][0] = 0;
        dp[prices.length][1] = 0;
        for (int i = prices.length - 1; i >= 0; i--) {
            for (int j = 0; j <= 1; j++) {
                int take = 0;
                int not_take = 0;
                if (j == 0) {
                    take = -prices[i] + dp[i + 1][1];
                    not_take = dp[i + 1][0];
                } else {
                    take = prices[i] + dp[i + 1][0];
                    not_take = dp[i + 1][1];
                }
                dp[i][j] = Math.max(take, not_take);
            }
        }
        return dp[0][0];
    }
}


//Memoization
class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];
        for (int i = 0; i < prices.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return check(prices, 0, 0, dp);
    }

    private int check(int[] prices, int i, int buy, int[][] dp) {
        if (i == prices.length)
            return 0;
        int take = 0;
        int not_take = 0;
        if (dp[i][buy] != -1)
            return dp[i][buy];
        if (buy == 0) {
            take = -prices[i] + check(prices, i + 1, 1, dp);
            not_take = check(prices, i + 1, 0, dp);
        } else {
            //sell
            take = prices[i] + check(prices, i + 1, 0, dp);
            not_take = check(prices, i + 1, 1, dp);
        }
        return Math.max(take, not_take);
    }
}
