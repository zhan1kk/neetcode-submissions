class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rowLen = grid.length;
        int colLen = grid[0].length;

        int maxArea = 0;
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[rowLen][colLen];
        int[][] directions = new int[][] {
            {0, 1}, {1, 0}, {-1, 0}, {0, -1}
        };

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    q.offer(new int[] {i, j});
                    visited[i][j] = true;
                    int area = 0;

                    while (!q.isEmpty()) {
                        int[] loc = q.poll();
                        area++;

                        for (int[] dir : directions) {
                            int nr = loc[0] + dir[0];
                            int nc = loc[1] + dir[1];

                            if (nr >= 0 && nr < rowLen && nc >= 0 && nc < colLen && grid[nr][nc] == 1 && !visited[nr][nc]) {
                                visited[nr][nc] = true;
                                q.offer(new int[] {nr, nc});
                            }
                        }
                    }
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        return maxArea;
    }
}