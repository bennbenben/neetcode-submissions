class Solution {
  private int maxArea;
  private int[][] grid;
  
  // DFS - Recursive
  public int maxAreaOfIsland(int[][] grid) {
    this.maxArea = 0;
    this.grid = grid;
    int xMax = grid.length; int yMax = grid[0].length;
    
    for (int x=0; x<xMax; x++) {
      for (int y=0; y<yMax; y++) {
        int islandArea = this.dfs(x, y, xMax, yMax);
        this.maxArea = Math.max(islandArea, this.maxArea);
      }
    }
    return this.maxArea;
  }
  
  private int dfs(int x, int y, int xMax, int yMax) {
    if (x<0 || y<0 || x>=xMax || y>=yMax) {
      return 0;
    }
    
    if (this.grid[x][y] == 1) {
      this.grid[x][y] = 0;
      int left = this.dfs(x-1, y, xMax, yMax);
      int right = this.dfs(x+1, y, xMax, yMax);
      int up = this.dfs(x, y+1, xMax, yMax);
      int down = this.dfs(x, y-1, xMax, yMax);
      
      int islandArea = 1 + left + right + up + down;
      return islandArea;
    
    } else {
      return 0;
    }
  }
}
