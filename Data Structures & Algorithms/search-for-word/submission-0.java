class Solution {
    public boolean exist(char[][] board, String word) {
        int rowLen = board.length;
        int colLen = board[0].length;
        int index = 0;
        boolean[][] visited = new boolean[rowLen][colLen];

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (word.charAt(index) == board[i][j]) {
                    if (search(board, word, visited, index, i, j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean search(char[][] board, String word, boolean[][] visited, int index, int nr, int nc) {
        if (nr < 0 || nr >= board.length || nc < 0 || nc >= board[0].length || visited[nr][nc] || board[nr][nc] != word.charAt(index)) return false;

        visited[nr][nc] = true;
        index++;

        if (index == word.length()) return true;

        boolean state = search(board, word, visited, index, nr + 1, nc) || search(board, word, visited, index, nr - 1, nc) || search(board, word, visited, index, nr, nc + 1) || search(board, word, visited, index, nr, nc - 1);

        visited[nr][nc] = false;
        return state;
    }
}