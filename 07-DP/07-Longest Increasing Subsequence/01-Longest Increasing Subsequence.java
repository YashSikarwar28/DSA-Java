//Run 2 loops one i and j, for every i run j from 0 to i-1 and check whther the nums[i] is greater than nums[j] if true update the frequency of the dp array at that particular i index.
//This is like tabulation but little bit different
class Solution {
    public int lengthOfLIS(int[] nums) {
        int max=1;
        int[] dp=new int[nums.length];
        //Every number is itself LIS.
        Arrays.fill(dp,1);
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                    max=Math.max(max,dp[i]);
                }
            }
        }
        return max;
    }
}


//Memoization
class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return check(nums, 0, -1, dp);
    }

    private int check(int[] nums, int i, int prev, int[][] dp) {
        if (i == nums.length)
            return 0;
        int take = 0;
        int not_take = 0;
        if (dp[i][prev + 1] != -1)
            return dp[i][prev + 1];
        if (prev == -1) {
            take = 1 + check(nums, i + 1, i, dp);
            not_take = check(nums, i + 1, prev, dp);
        } else {
            if (nums[i] > nums[prev]) {
                take = 1 + check(nums, i + 1, i, dp);
            }
            not_take = check(nums, i + 1, prev, dp);
        }
        return dp[i][prev + 1] = Math.max(take, not_take);
    }
}
