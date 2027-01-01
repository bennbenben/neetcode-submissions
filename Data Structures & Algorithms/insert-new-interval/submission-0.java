class Solution {
  public int[][] insert(int[][] intervals, int[] newInterval) {
    
    List<int[]> resultIntervalsList = new ArrayList<int[]>();
    boolean added = false;
    
    for (int i=0; i<intervals.length; i++) {
      int[] currentInterval = intervals[i];
      
      if (currentInterval[1] < newInterval[0]) {
        resultIntervalsList.add(currentInterval);
        continue;
      }
      
      if (currentInterval[0] <= newInterval[1]) {
        int[] mergedInterval = new int[2];
        mergedInterval[0] = Math.min(currentInterval[0], newInterval[0]);
        mergedInterval[1] = Math.max(currentInterval[1], newInterval[1]);
        newInterval = mergedInterval;
        continue;
      }
      
      if (added == false) {
        resultIntervalsList.add(newInterval);
        added = true;
      }
      
      resultIntervalsList.add(currentInterval);
    }
    
    if (added == false) {
      resultIntervalsList.add(newInterval);
    }
    
    int[][] resultIntervalArray = new int[resultIntervalsList.size()][2];
    for (int i=0; i<resultIntervalsList.size(); i++) {
      resultIntervalArray[i] = resultIntervalsList.get(i);
    }
    return resultIntervalArray;
  }
}
