class Solution {
  // DFS - Recursive with for-loop
  List<List<Integer>> combinations = new ArrayList<List<Integer>>();
  
  public List<List<Integer>> combinationSum(int[] nums, int target) {
    this.combinations.clear();
    List<Integer> currentSubset = new ArrayList<Integer>();
    this.dfs(0, nums, target, currentSubset);
    return this.combinations;
  }

  private void dfs(int index, int[] nums, int target, List<Integer> subset) {
    if (target == 0) {
      this.combinations.add(new ArrayList<Integer>(subset));
      return;
    }

    if (target < 0 || index == nums.length) {
      return;
    }

    for (int i=index; i<nums.length; i++) {
      subset.add(nums[i]);
      this.dfs(i, nums, target-nums[i], subset);
      subset.remove(subset.size()-1);
    }
  }
}
