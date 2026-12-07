//In this question we have to go from top to bottome and bottom to top while collectiong the max cherries. The key observation is that instead of making 2 paths we will make only one path.
//Both the path will start from 0 and move till bottom and collect the cherries, if they are one same cell we collect once otherwise twice.
//For this question we only have 4 directions 2 for first and the other 2 for second therefore we make 4 different functions and take the max result.
//First write ther recursion dp states will come naturally after recursion is written perfectly.

class Solution {
    public int cherryPickup(int[][] grid) {
        int[][][][] dp = new int[grid.length][grid[0].length][grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                for (int k = 0; k < grid.length; k++) {
                    Arrays.fill(dp[i][j][k], -1000);
                }
            }
        }
        return Math.max(0, check(grid, 0, 0, 0, 0, dp));
    }

    private int check(int[][] grid, int r1, int r2, int c1, int c2, int[][][][] dp) {
        if (r1 < 0 || r2 < 0 || r1 >= grid.length || r2 >= grid[0].length || c1 < 0 || c2 < 0 || c1 >= grid.length
                || c2 >= grid[0].length || grid[r1][c1] == -1 || grid[r2][c2] == -1)
            return (int) -1e9;

        if (r1 == grid.length - 1 && c1 == grid[0].length - 1) {
            return grid[r1][c1];
        }
        if (dp[r1][c1][r2][c2] != -1000) {
            return dp[r1][c1][r2][c2];
        }
        int cherries = 0;
        if (r1 == r2 && c1 == c2) {
            cherries = grid[r1][c1];
        } else {
            cherries += grid[r1][c1] + grid[r2][c2];
        }
        //down,down
        //down,right
        //right,down
        //right,right
        int dd = cherries + check(grid, r1 + 1, r2 + 1, c1, c2, dp);
        int dr = cherries + check(grid, r1 + 1, r2, c1, c2 + 1, dp);
        int rd = cherries + check(grid, r1, r2 + 1, c1 + 1, c2, dp);
        int rr = cherries + check(grid, r1, r2, c1 + 1, c2 + 1, dp);
        return dp[r1][c1][r2][c2] = Math.max(Math.max(dd, dr), Math.max(rd, rr));
    }
}
