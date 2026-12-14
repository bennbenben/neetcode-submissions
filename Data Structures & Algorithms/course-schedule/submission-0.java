class Solution {
  private Map<Integer, List<Integer>> preRequisitesMap = new HashMap<Integer, List<Integer>>();
  private Set<Integer> visiting = new HashSet<Integer>();
  private Set<Integer> verifiedSafe = new HashSet<Integer>();
  
  public boolean canFinish(int numCourses, int[][] prerequisites) {
    for (int i=0; i<numCourses; i++) {
      this.preRequisitesMap.put(i, new ArrayList<Integer>());
    }
    
    for (int[] prereq: prerequisites) {
      int course = prereq[0];
      List<Integer> coursePrereqs = this.preRequisitesMap.get(course);
      coursePrereqs.add(prereq[1]);
    }
    
    for (int i=0; i<numCourses; i++) {
      boolean hasCycle = this.hasCycle(i);
      if (hasCycle == true) {
        return false;
      } 
    }
    
    return true;
  }
  
  private boolean hasCycle(int course) {
    if (this.verifiedSafe.contains(course)) {
      return false;
    }
    
    if (visiting.contains(course)) {
      return true;
    }
    
    List<Integer> coursePrereqs = this.preRequisitesMap.get(course);
    if (coursePrereqs.isEmpty()) {
      return false;
    }
    
    this.visiting.add(course);
    for (Integer nextPrereq : coursePrereqs) {
      boolean nextPrereqHasCycle = this.hasCycle(nextPrereq);
      if (nextPrereqHasCycle == true) {
        return true;
      }
    }
    
    this.visiting.remove(course);
    this.verifiedSafe.add(course);
    
    return false;
  }
}
