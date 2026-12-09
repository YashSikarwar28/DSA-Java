//Start BFS as it is asking shortest distance and for boundary check the proper conditions and apply accordingly
//One important thing to note is that the corner indices should not be equal to the entrance indices
class Pair {
    int x;
    int y;
    int steps;

    Pair(int x, int y, int steps) {
        this.x = x;
        this.y = y;
        this.steps = steps;
    }
}

class Solution {
    int[] row = { -1, 0, 1, 0 };
    int[] col = { 0, -1, 0, 1 };

    public int nearestExit(char[][] maze, int[] entrance) {
        boolean[][] b = new boolean[maze.length][maze[0].length];
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(entrance[0], entrance[1], 0));
        b[entrance[0]][entrance[1]] = true;
        while (!q.isEmpty()) {
            Pair p = q.poll();
            int rr = p.x;
            int cc = p.y;
            int dis = p.steps;
            //if either rr and cc are on the 4 corner than the other one can be anywhere and one important thing the indices should not be equal to the entrance indices
            if (rr == 0 && (rr != entrance[0] || cc != entrance[1]))
                return dis;
            if (rr == maze.length - 1 && (rr != entrance[0] || cc != entrance[1]))
                return dis;
            if (cc == 0 && (rr != entrance[0] || cc != entrance[1]))
                return dis;
            if (cc == maze[0].length - 1 && (rr != entrance[0] || cc != entrance[1]))
                return dis;

            //This logic also works but the above is a slight better

            // for (int i = 0; i < maze.length; i++) {
            //     if (rr == i && cc == 0 && (rr != entrance[0] || cc != entrance[1]))
            //         return dis;
            // }
            // for (int j = 0; j < maze[0].length; j++) {
            //     if (rr == 0 && cc == j && (rr != entrance[0] || cc != entrance[1]))
            //         return dis;
            // }
            // for (int i = 0; i < maze.length; i++) {
            //     if ((rr == i) && cc == (maze[0].length - 1) && (rr != entrance[0] || cc != entrance[1]))
            //         return dis;
            // }
            // for (int j = 0; j < maze[0].length; j++) {
            //     if (rr == (maze.length - 1) && cc == j && (rr != entrance[0] || cc != entrance[1]))
            //         return dis;
            // }
          
            for (int i = 0; i < 4; i++) {
                int nr = rr + row[i];
                int nc = cc + col[i];
                if (nr >= 0 && nc >= 0 && nr < maze.length && nc < maze[0].length && !b[nr][nc]
                        && maze[nr][nc] != '+') {
                    b[nr][nc] = true;
                    q.add(new Pair(nr, nc, dis + 1));
                }
            }
        }
        return -1;
    }
}
