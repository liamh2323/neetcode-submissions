class Solution {
    public int search(int[] nums, int target) {
        int end = nums.length-1;
        int start = 0;

        while(start <= end){
            int midpoint =  start + (( end - start) /2);
            if(target < nums[midpoint]){
                end = midpoint -1 ;
            }else if(target > nums[midpoint]) {
                start = midpoint +1;
            }else return midpoint;
        }
        return -1;
    }
}
