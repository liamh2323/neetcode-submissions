class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> combinations = new ArrayList<>();
        List<Integer> copy = new ArrayList<>();
        Arrays.sort(nums);
        allValues(0,copy, combinations, nums , target, 0);
        return combinations;
    }

    public void allValues(int i,List<Integer> copy, List<List<Integer>> combinations, int[] nums, int target, int sum){

        if(sum == target){
            combinations.add(new ArrayList(copy));
            return;
        }
        if(sum > target) return;
        if(i >= nums.length) return;
        if(nums[i] > target) return;
        copy.add(nums[i]);
        allValues(i,copy,combinations,nums,target,sum + nums[i]);
        copy.remove(copy.size()-1);
        allValues(i+1,copy,combinations,nums,target,sum);
        return;
    }
}
