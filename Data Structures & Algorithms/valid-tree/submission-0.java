class Solution {
  Map<Integer, List<Integer>> edgesMap = new HashMap<Integer, List<Integer>>();
  Set<Integer> visiting = new HashSet<Integer>();
  private boolean hasCycle = false;
  
  public boolean validTree(int n, int[][] edges) {
    for (int i=0; i<n; i++) {
      this.edgesMap.put(i, new ArrayList<Integer>());
    }
    
    for (int[] edge : edges) {
      List<Integer> edgeA = this.edgesMap.get(edge[0]);
      edgeA.add(edge[1]);
      
      List<Integer> edgeB = this.edgesMap.get(edge[1]);
      edgeB.add(edge[0]);
    }
    
    this.dfs(0, -1);
    
    if (this.hasCycle == false && this.visiting.size()==n) {
      return true;
    } else {
      return false;
    }
    
  }
  
  private void dfs(int edge, int prevEdge) {
    if (this.visiting.contains(edge)) {
      this.hasCycle = true;
      return;
    }
    
    this.visiting.add(edge); 
    List<Integer> edgeNeighbours = this.edgesMap.get(edge); 
    for (Integer edgeNeighbour : edgeNeighbours) {
      if (edgeNeighbour == prevEdge) {
        continue;
      }
      
      this.dfs(edgeNeighbour, edge); 
    }
    
  }
}
