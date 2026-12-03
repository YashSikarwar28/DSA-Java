//3d DP
//We can buy and sell stock but only 2 times
//One state for index, one for denoting when to buy and sell, and one for counting how much we have stocks remain out of two.
//In this question we will increase the stock count when we sell the stock not when we buy it, I did this mistake which cause error.
//Take a look at the base case as well.

class Solution {
    public int maxProfit(int[] prices) {
        int[][] prev = new int[2][3];
        int[][] after = new int[2][3];
        prev[0][0] = 0;
        prev[1][0] = 0;
        for (int i = prices.length - 1; i >= 0; i--) {
            for (int j = 0; j < 2; j++) {
                for (int k = 1; k < 3; k++) {
                    int take = 0;
                    int not_take = 0;
                    if (j == 0) {
                        take = -prices[i] + prev[1][k];
                        not_take = prev[0][k];
                    } else {
                        take = prices[i] + prev[0][k - 1];
                        not_take = prev[1][k];
                    }
                    prev[j][k] = Math.max(take, not_take);
                }
            }
            after = prev;
        }
        return after[0][2];
    }
}



class Solution {
    public int maxProfit(int[] prices) {
        //prices,buy,cap
        int[][][] dp = new int[prices.length + 1][2][3];
        //First base case - i==prices.length
        for (int j = 0; j < 2; j++) {
            for (int k = 0; k < 3; k++) {
                dp[prices.length][j][k] = 0;
            }
        }
        //second test case - cap==0
        for (int i = 0; i <= prices.length; i++) {
            for (int j = 0; j < 2; j++) {
                dp[i][j][0] = 0;
            }
        }
        for (int i = prices.length - 1; i >= 0; i--) {
            for (int j = 0; j < 2; j++) {
                for (int k = 1; k < 3; k++) {
                    int take = 0;
                    int not_take = 0;
                    if (j == 0) {
                        take = -prices[i] + dp[i + 1][1][k];
                        not_take = dp[i + 1][0][k];
                    } else {
                        take = prices[i] + dp[i + 1][0][k - 1];
                        not_take = dp[i + 1][1][k];
                    }
                    dp[i][j][k] = Math.max(take, not_take);
                }
            }
        }
        return dp[0][0][2];
    }
}



class Solution {
    public int maxProfit(int[] prices) {
        //buy-0,1 , cap-0,1,2
        int[][][] dp=new int[prices.length][2][3];
        for(int i=0;i<prices.length;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return check(prices,0,0,2,dp);
    }
    private int check(int[] prices,int i,int buy,int cap,int[][][]dp){
        if(i==prices.length)return 0;
        if(cap==0)return 0;
        int take=0;
        int not_take=0;
        if(buy==0){
            take=-prices[i]+check(prices,i+1,1,cap,dp);
            not_take=check(prices,i+1,0,cap,dp);
        }else{
            take=prices[i]+check(prices,i+1,0,cap-1,dp);
            not_take=check(prices,i+1,1,cap,dp);
        }
        return dp[i][buy][cap]=Math.max(take,not_take);
    }
}
