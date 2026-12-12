class Solution {
  public void islandsAndTreasure(int[][] grid) {
    int numOfLand = 0;
    Queue<int[]> queue = new LinkedList<int[]>();
    
    for (int i=0; i<grid.length; i++) {
      for (int j=0; j<grid[i].length; j++) {
        if (grid[i][j] == 0) {
          queue.offer(new int[] {i, j});
        } else if (grid[i][j] == Integer.MAX_VALUE) {
          numOfLand += 1;
        }
      }
    }
    
    int level = 1;
    while (!queue.isEmpty() && numOfLand>0) {
      int levelSize = queue.size();
      for (int levelCount=0; levelCount<levelSize; levelCount++) {
        int[] coords = queue.poll();
        int i = coords[0]; int j = coords[1];
        
        if (i+1<grid.length && grid[i+1][j] == Integer.MAX_VALUE) {
          grid[i+1][j] = level;
          queue.offer(new int[] {i+1, j});
          numOfLand -= 1;
        }
        
        if (i-1>=0 && grid[i-1][j] == Integer.MAX_VALUE) {
          grid[i-1][j] = level;
          queue.offer(new int[] {i-1, j});
          numOfLand -= 1;
        }
        
        if (j+1<grid[i].length && grid[i][j+1] == Integer.MAX_VALUE) {
          grid[i][j+1] = level;
          queue.offer(new int[] {i, j+1});
          numOfLand -= 1;
        }
        
        if (j-1>=0 && grid[i][j-1] == Integer.MAX_VALUE) {
          grid[i][j-1] = level;
          queue.offer(new int[] {i, j-1});
          numOfLand -= 1;
        }
      }
      level += 1;
    }
    
  }
}
