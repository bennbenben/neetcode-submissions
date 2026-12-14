class Solution {
  Map<Integer, List<Integer>> prerequisitesMap = new HashMap<Integer, List<Integer>>();
  Set<Integer> visiting = new HashSet<Integer>();
  private boolean hasCycle = false;
  List<Integer> safeCoursesList = new ArrayList<Integer>();
  Set<Integer> safeCoursesSet = new HashSet<Integer>();
  
  public int[] findOrder(int numCourses, int[][] prerequisites) {
    
    for (int i=0; i<numCourses; i++) {
      this.prerequisitesMap.put(i, new ArrayList<Integer>());
    }
    
    for (int[] prerequisite : prerequisites) {
      int course = prerequisite[0];
      List<Integer> coursePrerequisites = this.prerequisitesMap.get(course);
      coursePrerequisites.add(prerequisite[1]);
    }
    
    for (int i=0; i<numCourses; i++) {
      this.dfs(i);
      if (this.hasCycle == true) {
        return new int[] {};
      }
    }
    
    int[] result = new int[this.safeCoursesList.size()];
    for (int i=0; i<this.safeCoursesList.size(); i++) {
      result[i] = this.safeCoursesList.get(i);
    }
    
    return result;
  }
  
  private void dfs(int course) {
    
    if (this.safeCoursesSet.contains(course)) {
      return;
    }
    
    if (this.visiting.contains(course)) {
      this.hasCycle = true;
      return;
    } else {
      this.visiting.add(course);
    }
    
    List<Integer> coursePrerequisites = this.prerequisitesMap.get(course);
    for (Integer coursePrerequisite : coursePrerequisites) {
      this.dfs(coursePrerequisite);
      if (this.hasCycle == true) {
        return;
      }
    }
    
    this.visiting.remove(course);
    this.safeCoursesList.add(course);
    this.safeCoursesSet.add(course);
  }
}
