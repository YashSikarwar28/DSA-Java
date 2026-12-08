//Start looping in the grid and when you see 1 start dfs from that index, this dfs will cover the entire island and put all these indices into queue. Stop when you have covered one island i.e apply dfs only once
//Then apply bfs from the queue values which you have inserted and when you encounter the first one that is our answer.
//Applying bfs syntax is little bit changed have a look at that.

class Pair {
    int x;
    int y;

    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Solution {
    Queue<Pair> q = new LinkedList<>();
    int[] row = { -1, 0, 1, 0 };
    int[] col = { 0, -1, 0, 1 };

    public int shortestBridge(int[][] grid) {
        boolean[][] b = new boolean[grid.length][grid[0].length];
        boolean first = false;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !b[i][j] && first == false) {
                    first = true;
                    dfs(grid, i, j, q, b);
                }
            }
        }
        int count = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                Pair p = q.poll();
                int rr = p.x;
                int cc = p.y;
                for (int k = 0; k < 4; k++) {
                    int newrow = rr + row[k];
                    int newcol = cc + col[k];
                    if (newrow >= 0 && newcol >= 0 && newrow < grid.length && newcol < grid[0].length
                            && !b[newrow][newcol]) {
                        if (grid[newrow][newcol] == 1)
                            return count;
                        b[newrow][newcol] = true;
                        q.add(new Pair(newrow, newcol));
                    }
                }
            }
            count++;
        }
        return -1;
    }

    private void dfs(int[][] grid, int i, int j, Queue<Pair> q, boolean[][] b) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || b[i][j] || grid[i][j] == 0)
            return;
        b[i][j] = true;
        q.add(new Pair(i, j));
        for (int k = 0; k < 4; k++) {
            int nr = i + row[k];
            int nc = j + col[k];
            dfs(grid, nr, nc, q, b);
        }
    }
}
