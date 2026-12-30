class Solution {
    public List<List<Integer>> permute(int[] nums) {
      List<List<Integer>> res = new ArrayList<>();
      List<Integer> perms = new ArrayList<>();
      boolean[] chosen = new boolean[nums.length];
      permutations(nums,perms,res,chosen);  
      return res;
    }

    public void permutations(int[] nums, List<Integer> perms, List<List<Integer>> res, boolean[] chosen){
        if(perms.size() == nums.length){
            res.add(new ArrayList<>(perms));
            return;
        }
        for(int j = 0; j < nums.length; j++){
            if(!chosen[j]){
                chosen[j] = true;
                perms.add(nums[j]);
                permutations(nums,perms,res,chosen);
                perms.remove(perms.size() -1);
                chosen[j] = false;
            }
        }
        return;  
    }
}
