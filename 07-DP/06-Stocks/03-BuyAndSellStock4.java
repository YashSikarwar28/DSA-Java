//Similar to previous but we can buy and sell K number of times
class Solution {
    public int maxProfit(int k, int[] prices) {
        int[][][] dp = new int[prices.length + 1][k + 1][2];
        for (int i = 0; i <= k; i++) {
            for (int j = 0; j <= 1; j++) {
                dp[prices.length][i][j] = 0;
            }
        }
        for (int i = 0; i <= prices.length; i++) {
            for (int j = 0; j <= 1; j++) {
                dp[i][0][j] = 0;
            }
        }
        for (int i = prices.length - 1; i >= 0; i--) {
            for (int j = 1; j <= k; j++) {
                for (int l = 0; l <= 1; l++) {
                    int take = 0;
                    int not_take = 0;
                    if (l == 0) {
                        take = -prices[i] + dp[i + 1][j][1];
                        not_take = dp[i + 1][j][0];
                    } else {
                        take = prices[i] + dp[i + 1][j - 1][0];
                        not_take = dp[i + 1][j][1];
                    }
                    dp[i][j][l] = Math.max(take, not_take);
                }
            }
        }
        return dp[0][k][0];
    }
}

class Solution {
    public int maxProfit(int k, int[] prices) {
        int[][][] dp=new int[prices.length][k+1][2];
        for(int i=0;i<prices.length;i++){
            for(int j=0;j<=k;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return check(k,prices,0,0,dp);
    }
    private int check(int k,int[] prices,int i,int buy,int[][][] dp){
        if(k==0){
            return 0;
        }
        if(i==prices.length){
            return 0;
        }
        int take=0;
        int not_take=0;
        if(dp[i][k][buy]!=-1) return dp[i][k][buy];
        if(buy==0){
            take=-prices[i]+check(k,prices,i+1,1,dp);
            not_take=check(k,prices,i+1,0,dp);
        }else{
            take=prices[i]+check(k-1,prices,i+1,0,dp);
            not_take=check(k,prices,i+1,1,dp);
        }
        return dp[i][k][buy]=Math.max(take,not_take);
    }
}
