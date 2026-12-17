class Solution {
  Map<Integer, List<Integer>> edgesMap = new HashMap<Integer, List<Integer>>();
  Set<Integer> visited = new HashSet<Integer>();
  private int numberOfIslands = 0;
  
  public int countComponents(int n, int[][] edges) {
    
    for (int i=0; i<n; i++) {
      List<Integer> edgeNeighboursList = new ArrayList<Integer>();
      this.edgesMap.put(i, edgeNeighboursList);
    }
    
    for (int[] edgeNeighbour : edges) {
      int edgeA = edgeNeighbour[0]; int edgeB = edgeNeighbour[1];
      List<Integer> edgeNeighbourAList = this.edgesMap.get(edgeA);
      edgeNeighbourAList.add(edgeB);
      
      List<Integer> edgeNeighbourBList = this.edgesMap.get(edgeB);
      edgeNeighbourBList.add(edgeA);
    }
    
    for (int i=0; i<n; i++) {
      if (this.visited.contains(i)) {
        continue;  
      } else {
        this.numberOfIslands += 1;
        this.dfs(i);
      }
    }
    
    return this.numberOfIslands;
  }
  
  private void dfs(int node) {
    if (this.visited.contains(node)) {
      return;
    }
    
    this.visited.add(node);
    
    List<Integer> edgeNeighboursList = this.edgesMap.get(node);
    for (Integer neighbour : edgeNeighboursList) {
      this.dfs(neighbour);
    }
  }
}
