class Solution {
  // DFS - Recursive
  List<List<Integer>> combinations = new ArrayList<List<Integer>>();
  
  public List<List<Integer>> combinationSum(int[] nums, int target) {
    this.combinations.clear();
    List<Integer> currentCombination = new ArrayList<Integer>();
    this.dfsRecursive(0, nums, target, currentCombination);
    return this.combinations;
  }
  
  private void dfsRecursive(int index, int[] nums, int target, List<Integer> combination) {
    // accumulate if success
    if (target == 0) {
      this.combinations.add(new ArrayList<Integer>(combination));
      return;
    }
    
    // if target reached negative, or end of the index traversing
    if (index >= nums.length || target < 0) {
      return;
    }
    
    // choose the current index
    combination.add(nums[index]);
    this.dfsRecursive(index, nums, target-nums[index], combination); // choose the current one x number of times
    // skip current index
    combination.remove(combination.size()-1);
    this.dfsRecursive(index+1, nums, target, combination); 
  }

}
