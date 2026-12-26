class Solution {

  int[] parent = new int[] {};
  int[] size = new int[] {};
  private boolean hasCycle = false;

  public boolean validTree(int n, int[][] edges) {
    this.parent = new int[n];
    this.size = new int[n];
    
    for (int i=0; i<n; i++) {
      this.parent[i] = i;
      this.size[i] = 1;
    }
    
    for (int[] edge : edges) {
      int edgeA = edge[0];
      int edgeB = edge[1];
      this.unionFind(edgeA, edgeB);
      if (this.hasCycle == true) {
        return false;
      }
    }
    
    int components = 0;
    for (int i=0; i<n; i++) {
      if (this.parent[i] == i) {
        components += 1;
      }
    }
    
    if (components == 1) {
      return true;
    } else {
      return false;
    }
  }
  
  private void unionFind(int a, int b) {
    int rootA = this.unionFindRoot(a);
    int rootB = this.unionFindRoot(b);
    
    if (rootA == rootB) {
      this.hasCycle = true;
      return;
    }
    
    if (size[rootA] >= size[rootB]) {
      this.parent[rootB] = rootA;
      this.size[rootA] += this.size[rootB];
    } else {
      this.parent[rootA] = rootB;
      this.size[rootB] += this.size[rootA];
    }
    return;
  }
  
  private int unionFindRoot(int node) {
    int parentNode = this.parent[node];
    while (parentNode != node) {
      node = parentNode;
      parentNode = this.parent[node];
    }
    
    return parentNode;
  }
}
