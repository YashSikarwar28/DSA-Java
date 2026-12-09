//The main condition to check here is when can we make the movement, take the current value from grid and check whether its ith bit is 1 using bitwise operations and then add the direction to the indices.
//If it goes out of bound return the answer else add in queue.
class Pair {
    int x;
    int y;
    int dist;

    Pair(int x, int y, int dist) {
        this.x = x;
        this.y = y;
        this.dist = dist;
    }
}

class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        //up,right,down,left
        int[] row = { -1, 0, 1, 0 };
        int[] col = { 0, 1, 0, -1 };
        boolean[][] b = new boolean[grid.length][grid[0].length];
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(target[0], target[1], 0));
        b[target[0]][target[1]] = true;
        while (!q.isEmpty()) {
            Pair p = q.poll();
            int rr = p.x;
            int cc = p.y;
            int distance = p.dist;
            int val = grid[rr][cc];
            for (int i = 0; i < 4; i++) {
                if ((val & (1 << i)) != 0) {
                    int nr = rr + row[i];
                    int nc = cc + col[i];
                    if (nr < 0 || nc < 0 || nr == grid.length || nc == grid[0].length) {
                        return distance + 1;
                    }
                    if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && !b[nr][nc]) {
                        b[nr][nc] = true;
                        q.add(new Pair(nr, nc, distance + 1));
                    }
                }
            }

            //Its not confirm that it will give a 4 length binary string...

            //String str = Integer.toBinaryString(val);
            // for (int i = 0; i < str.length(); i++) {
            //     if (str.charAt(i) == '0' && i == 0) {
            //         int nr = rr - 1;
            //         int nc = cc;
            //         if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && !b[nr][nc]) {
            //             b[nr][nc] = true;
            //             q.add(new Pair(nr, nc, distance + 1));
            //         }
            //         if (nr == -1 || nc == -1)
            //             return distance + 1;
            //     } else if (str.charAt(i) == '0' && i == 1) {
            //         int nr = rr;
            //         int nc = cc + 1;
            //         if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && !b[nr][nc]) {
            //             b[nr][nc] = true;
            //             q.add(new Pair(nr, nc, distance + 1));
            //         }
            //         if (nr == -1 || nc == -1)
            //             return distance + 1;
            //     } else if (str.charAt(i) == '0' && i == 2) {
            //         int nr = rr + 1;
            //         int nc = cc;
            //         if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && !b[nr][nc]) {
            //             b[nr][nc] = true;
            //             q.add(new Pair(nr, nc, distance + 1));
            //         }
            //         if (nr == -1 || nc == -1)
            //             return distance + 1;
            //     } else {
            //         int nr = rr;
            //         int nc = cc - 1;
            //         if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && !b[nr][nc]) {
            //             b[nr][nc] = true;
            //             q.add(new Pair(nr, nc, distance + 1));
            //         }
            //         if (nr == -1 || nc == -1)
            //             return distance + 1;
            //     }
            // }
        }
        return -1;
    }
}
