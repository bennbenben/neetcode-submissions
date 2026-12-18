class Solution {
  Map<Integer, List<Integer>> edgesMap = new HashMap<Integer, List<Integer>>();
  Set<Integer> visited = new HashSet<Integer>();
  
  public int[] findRedundantConnection(int[][] edges) {
    for (int i=1; i<=edges.length; i++) {
      this.edgesMap.put(i, new ArrayList<Integer>());
    }
    
    for (int[] edgeArray : edges) {
      int start = edgeArray[0];
      int destination = edgeArray[1];
      
      this.visited.clear();
      this.dfs(start);
      
      if (this.visited.contains(destination)) {
        return edgeArray;
      } else {
        this.edgesMap.get(start).add(destination);
        this.edgesMap.get(destination).add(start);
      }
    }
    
    return new int[] {};
  }
  
  private void dfs(int node) {
    if (this.visited.contains(node)) {
      return;
    }
    
    this.visited.add(node);
    List<Integer> edgeNeighbours = this.edgesMap.get(node);
    for (Integer neighbour : edgeNeighbours) {
      this.dfs(neighbour);
    }
  }
}
