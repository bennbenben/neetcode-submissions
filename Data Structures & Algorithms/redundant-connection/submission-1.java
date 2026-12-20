class Solution {
  private int[] parent;
  private int[] size;
  
  public int[] findRedundantConnection(int[][] edges) {
    this.parent = new int[edges.length+1];
    this.size = new int[edges.length+1];
    
    for (int i=1; i<=edges.length; i++) {
      this.parent[i] = i; 
      this.size[i] = 1;
    }
    
    for (int[] edge : edges) {
      int a = edge[0]; 
      int b = edge[1];
      
      boolean unionIfDiffRoot = this.union(a, b);
      if (unionIfDiffRoot == false) {
        return edge;
      }
    }
    
    return new int[] {};
  }
  
  private boolean union(int a, int b) { 
    int rootA = this.findRootRecursive(a);
    int rootB = this.findRootRecursive(b);
    
    if (rootA == rootB) {
      return false;
    }
    
   if (this.size[rootA] >= this.size[rootB]) {
     this.parent[rootB] = this.parent[rootA];
     this.size[rootA] += this.size[rootB];
   
   } else {
     this.parent[rootA] = this.parent[rootB];
     this.size[rootB] += this.size[rootA];
   }
   
   return true;
  }
  
  private int findRootRecursive(int node) {
    int parentNode = this.parent[node];
    if (parentNode != node) {
      int root = this.findRootRecursive(parentNode);
      this.parent[node] = root;
    }
    return this.parent[node];
  }
  
  private int findRootIterative(int node) {
    while (this.parent[node] != node) {
      node = this.parent[node];
    }
    return this.parent[node];
  }
}
