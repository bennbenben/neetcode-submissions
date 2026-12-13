class Solution {
  boolean[][] pacificBoolean;
  boolean[][] atlanticBoolean;
  
  public List<List<Integer>> pacificAtlantic(int[][] heights) {
    this.pacificBoolean = new boolean[heights.length][heights[0].length];
    this.atlanticBoolean = new boolean[heights.length][heights[0].length];
    
    for (int i=0; i<heights.length; i++) {
      for (int j=0; j<heights[i].length; j++) {
        if (i==0 || j==0) {
          this.dfs(i, j, heights, this.pacificBoolean);
        } 
        
        if (i==(heights.length-1) || j==heights[i].length-1) {
          this.dfs(i, j, heights, this.atlanticBoolean);
        }
        
      }
    }
    
    List<List<Integer>> oceanCoords = new ArrayList<List<Integer>>();
    for (int i=0; i<heights.length; i++) {
      for (int j=0; j<heights[i].length; j++) {
        if (this.pacificBoolean[i][j] == true && this.atlanticBoolean[i][j] == true) {
          oceanCoords.add(List.of(i, j));
        }
      }
    }
    
    return oceanCoords;
  }
  
  private void dfs(int i, int j, int[][] heights, boolean[][] ocean) {
    if (ocean[i][j] == true) {
      return;
    }
    
    ocean[i][j] = true;
    
    if (i+1 < heights.length) {
      if (heights[i+1][j] >= heights[i][j]) {
        this.dfs(i+1, j, heights, ocean);
      }
    }
    
    if (i-1 >= 0) {
      if (heights[i-1][j] >= heights[i][j]) {
        this.dfs(i-1, j, heights, ocean);
      }
    }
    
    if (j+1 < heights[i].length) {
      if (heights[i][j+1] >= heights[i][j]) {
        this.dfs(i, j+1, heights, ocean);
      }
    }
    
    if (j-1 >= 0) {
      if (heights[i][j-1] >= heights[i][j]) {
        this.dfs(i, j-1, heights, ocean);
      }
    }
  }
}
