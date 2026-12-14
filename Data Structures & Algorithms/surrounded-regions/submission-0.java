class Solution {
  private boolean[][] booleanBoard;
  
  public void solve(char[][] board) {
    this.booleanBoard = new boolean[board.length][board[0].length];
    
    for (int i=0; i<board.length; i++) {
      for (int j=0; j<board[i].length; j++) {
        if (i==0 || i==board.length-1 || j==0 || j==board[i].length-1) {
          this.dfs(i, j, board);
          continue;
        }
      }
    }
    
    for (int i=0; i<board.length; i++) {
      for (int j=0; j<board[i].length; j++) {
        if (board[i][j] == 'O') {
          if (this.booleanBoard[i][j] == true) {
            continue;
          } else {
            board[i][j] = 'X';
          }
        }
      }
    }
    
  }
  
  private void dfs(int i, int j, char[][] board) {
    if (this.booleanBoard[i][j] == true) {
      return;
    }
    
    if (board[i][j] == 'O') {
      this.booleanBoard[i][j] = true;
    } else {
      return;
    }
    
    // check for within bounds
    if (i+1 < board.length) {
      this.dfs(i+1, j, board);
    }
    
    if (i-1 >= 0) {
      this.dfs(i-1, j, board);
    }
    
    if (j+1 < board[i].length) {
      this.dfs(i, j+1, board);
    }
    
    if (j-1 >= 0) {
      this.dfs(i, j-1, board);
    }
  }
}
