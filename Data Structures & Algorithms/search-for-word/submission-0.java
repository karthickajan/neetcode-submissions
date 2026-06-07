class Solution {
    public boolean exist(char[][] board, String word) {
        char[] w = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, i, j, w, 0)) return true;
            }
        }
        return false;
    }
    private boolean dfs(char[][] board, int r, int c, char[] word, int i) {
        if (i == word.length) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word[i]) {
            return false;
        }
        board[r][c] = '#';
        boolean found = dfs(board, r + 1, c, word, i + 1) || 
                        dfs(board, r - 1, c, word, i + 1) || 
                        dfs(board, r, c + 1, word, i + 1) || 
                        dfs(board, r, c - 1, word, i + 1);
        
        board[r][c] = word[i];
        return found;
    }
}
