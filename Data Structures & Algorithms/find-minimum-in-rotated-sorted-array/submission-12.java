class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int end = nums.length -1;
        int min = nums[start];
        while(start <= end){
            int mid = start + ((end - start) /2);
            if(nums[start] < nums[end]) {
                min = Math.min(nums[start] , min);
                break;
            }
            min = Math.min(nums[mid],min);
            if(nums[mid] >= nums[start]){
                start = mid+1;
            }else{
                end = mid -1;
            }    
        }
        return min;
    }
}
