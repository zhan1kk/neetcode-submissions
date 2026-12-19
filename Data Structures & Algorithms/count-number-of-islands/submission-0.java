class Solution {
    public int numIslands(char[][] grid) {
        int islands = 0;
        int rowLen = grid.length;
        int colLen = grid[0].length;

        boolean[][] visited = new boolean[rowLen][colLen];
        int[][] neighbors = new int[][] {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (!visited[i][j] && grid[i][j] == '1') {
                    islands++;
                    visited[i][j] = true;
                    Queue<int[]> q = new ArrayDeque<>();
                    q.offer(new int[] {i, j});
                    
                    while (!q.isEmpty()) {
                        int[] loc = q.poll();

                        for (int[] neighbor : neighbors) {
                            int nr = loc[0] + neighbor[0];
                            int nc = loc[1] + neighbor[1];
                            if (nr >= 0 && nr < rowLen && nc >= 0 && nc < colLen && !visited[nr][nc] && grid[nr][nc] == '1') {
                                q.offer(new int[] {nr, nc});
                                visited[nr][nc] = true;
                            }
                        }
                    }
                }
            }
        }

        return islands;
    }
}