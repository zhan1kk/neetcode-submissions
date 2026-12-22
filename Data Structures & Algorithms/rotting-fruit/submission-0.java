class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> rotten = new ArrayDeque<>();
        int rowLen = grid.length;
        int colLen = grid[0].length;
        int minutes = 0;
        int fresh = 0;

        int[][] directions = {
            {0, 1}, {1, 0}, {-1, 0}, {0, -1}
        };

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == 2) {
                    rotten.offer(new int[] {i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!rotten.isEmpty() && fresh > 0) {
            int round = rotten.size();
            boolean infected = false;

            for (int i = 0; i < round; i++) {
                int[] loc = rotten.poll();

                for (int[] dir : directions) {
                    int nr = loc[0] + dir[0];
                    int nc = loc[1] + dir[1];

                    if (nr >= 0 && nr < rowLen &&
                        nc >= 0 && nc < colLen &&
                        grid[nr][nc] == 1) {

                        grid[nr][nc] = 2;
                        fresh--;
                        infected = true;

                        rotten.offer(new int[] {nr, nc});
                    }
                }
            }

            if (infected) minutes++;
        }

        return fresh == 0 ? minutes : -1;
    }
}