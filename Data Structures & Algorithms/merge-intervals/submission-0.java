class Solution {
  public int[][] merge(int[][] intervals) {
    List<int[]> mergedIntervalsList = new ArrayList<int[]>();
    Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
    int[] currentInterval = intervals[0];
    
    for (int i=1; i<intervals.length; i++) {
      int[] nextInterval = intervals[i];
      
      if (currentInterval[1] < nextInterval[0]) { // [current] [new] 
        mergedIntervalsList.add(currentInterval);
        currentInterval = nextInterval;

      } else { // there is some sort of overlap. stretch the currentInterval
        currentInterval[0] = Math.min(currentInterval[0], nextInterval[0]);
        currentInterval[1] = Math.max(currentInterval[1], nextInterval[1]);
      }
    }
    
    mergedIntervalsList.add(currentInterval);
    int[][] mergedIntervalsArray = new int[mergedIntervalsList.size()][2];
    for (int i=0; i<mergedIntervalsList.size(); i++) {
      mergedIntervalsArray[i] = mergedIntervalsList.get(i);
    }
    
    return mergedIntervalsArray;
  }

}
