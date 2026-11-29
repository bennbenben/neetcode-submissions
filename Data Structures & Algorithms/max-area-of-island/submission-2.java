class Solution {
  private int maxArea;
  private int[][] grid;
  
  // BFS - Iterative
  public int maxAreaOfIsland(int[][] grid) {
    this.maxArea = 0;
    this.grid = grid;
    
    for (int x=0; x<grid.length; x++) {
      for (int y=0; y<grid[x].length; y++) {
        if (this.grid[x][y] == 1) {
          int islandArea = this.bfs(x, y, grid.length, grid[x].length);
          this.maxArea = Math.max(this.maxArea, islandArea);  
        }
      }
    }
    
    return this.maxArea;
  }
  
  private int bfs(int x, int y, int xMax, int yMax) {
    int area = 0;
    
    Queue<int[]> queue = new LinkedList<int[]>();
    queue.offer(new int[] {x, y}); 
    this.grid[x][y] = 0; 
    area += 1;
    
    while (!queue.isEmpty()) {
      int[] coordinate = queue.poll();
      x = coordinate[0]; y = coordinate[1]; 
      
      if (x+1 < xMax && this.grid[x+1][y] == 1) { // down
        this.grid[x+1][y] = 0; 
        area += 1;
        queue.offer(new int[] {x+1, y});
      }
      
      if (x-1 >= 0 && this.grid[x-1][y] == 1) { // up
        this.grid[x-1][y] = 0; 
        area += 1;
        queue.offer(new int[] {x-1, y});
      }
        
      if (y-1 >= 0 && this.grid[x][y-1] == 1) { // left
        this.grid[x][y-1] = 0; 
        area += 1;
        queue.offer(new int[] {x, y-1});
      }
      
      if (y+1 < yMax && this.grid[x][y+1] == 1) { // right
        this.grid[x][y+1] = 0; 
        area += 1;
        queue.offer(new int[] {x, y+1});
      }
    }
    
    return area;
  }
}
