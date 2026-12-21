class Solution {
  private int[] parent;
  private int[] size;
  
  public int countComponents(int n, int[][] edges) {
    this.parent = new int[n];
    this.size = new int[n];
    
    for (int i=0; i<this.parent.length; i++) {
      this.parent[i] = i;
      this.size[i] = 1;
    }
    
    for (int[] edge : edges) {
      int edgeA = edge[0]; int edgeB = edge[1];
      this.union(edgeA, edgeB);
    }
    
    int components = 0;
    for (int i=0; i<n; i++) {
      if (parent[i] == i) {
        components += 1;
      }
    }
    
    return components;
  }
  
  private void union(int a, int b) {
    int rootA = this.findRootRecursive(a);
    int rootB = this.findRootRecursive(b);
    
    if (rootA == rootB) {
      return;
    }
    
    if (this.size[rootA] >= this.size[rootB]) {
      this.parent[rootB] = rootA;
      this.size[rootA] += this.size[rootB];
    } else {
      this.parent[rootA] = rootB;
      this.size[rootB] += this.size[rootA];
    }
  }
  
  private int findRootRecursive(int node) {
    int parentNode = this.parent[node];
    if (this.parent[node] != node) {
      int root = this.findRootRecursive(parentNode);
      this.parent[node] = root;
    }
    return this.parent[node];
  }
}
