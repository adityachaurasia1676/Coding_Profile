class Solution {
    public int search(int[] nums, int target) {
        return rec(0, nums.length - 1, nums, target) ;
    }
    public int rec(int low, int high ,int[] nums, int target){
        if(low > high){
            return -1 ;
        }
        int mid = low + (high - low) / 2 ;
        if(nums[mid] == target){
            return mid ;
        }else if(nums[mid] > target){
            return rec(low, mid - 1, nums, target) ;
        }else {
            return rec(mid + 1, high, nums, target) ;
        }
    }
}