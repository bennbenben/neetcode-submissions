class Solution {
  public int eraseOverlapIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> a[0] - b[0]); // sort by index_0 and ascending
    
    int[] currentInterval = intervals[0];
    int removalCount = 0;
    
    for (int i=1; i<intervals.length; i++) {
      int[] nextInterval = intervals[i];
      
      // eg: currentInterval = [1,2], nextInterval = [2,4]
      if (currentInterval[1] <= nextInterval[0]) {
        currentInterval = nextInterval;
        continue;
      
      // eg: currentInterval = [1,2], nextInterval = [1,4] (currentInterval[1] stretches shorter than nextInterval[1])
      } else if (currentInterval[1] < nextInterval[1]) {
        removalCount += 1;
        currentInterval = currentInterval;
      
      // eg: currentInterval = [1,4], nextInterval = [1,2] (currentInterval[1] stretches further than nextInterval[1])
      } else {
        removalCount += 1;
        currentInterval = nextInterval;
      }
    }
    
    return removalCount;
  }
}
