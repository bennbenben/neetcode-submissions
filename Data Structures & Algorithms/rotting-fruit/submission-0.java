class Solution {
  public int orangesRotting(int[][] grid) {
    int freshOrange = 0; int rottenOrange = 0;
    int minutes = 0;
    Queue<int[]> queue = new LinkedList<int[]>();
    
    for (int i=0; i<grid.length; i++) {
      for (int j=0; j<grid[i].length; j++) {
        if (grid[i][j] == 1) {
          freshOrange += 1;
        } else if (grid[i][j] == 2) {
          rottenOrange += 1;
          queue.offer(new int[] {i, j});
        } else {
          continue;
        }
      }
    }
    
    while (!queue.isEmpty() && freshOrange > 0) {
      int levelSize = queue.size();
      minutes += 1;
      for (int n=0; n<levelSize; n++) {
        
        int[] coordinates = queue.poll();
        int i=coordinates[0]; int j=coordinates[1];
        
        if (i+1 < grid.length && grid[i+1][j] == 1) {
          grid[i+1][j] = 2; 
          freshOrange -= 1;
          queue.offer(new int[] {i+1, j});
        }
        
        if (i-1 >= 0 && grid[i-1][j] == 1) {
          grid[i-1][j] = 2; 
          freshOrange -= 1;
          queue.offer(new int[] {i-1, j});
        }
        
        if (j+1 < grid[i].length && grid[i][j+1] == 1) {
          grid[i][j+1] = 2; 
          freshOrange -= 1;
          queue.offer(new int[] {i, j+1});
        }
        
        if (j-1 >= 0 && grid[i][j-1] == 1) {
          grid[i][j-1] = 2; 
          freshOrange -= 1;
          queue.offer(new int[] {i, j-1});
        }
      }
    }
    
    if (freshOrange > 0) {
      return -1;
    } else {
      return minutes;
    }
  }
}
