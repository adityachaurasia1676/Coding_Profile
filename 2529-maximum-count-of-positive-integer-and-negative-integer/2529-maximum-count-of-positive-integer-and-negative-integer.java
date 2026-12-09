class Solution {
    public int maximumCount(int[] nums) {
        int neg = 0 ; 
        int pov = 0 ;
        for(int i =0 ; i<nums.length;i++){
            if(nums[i] > 0){
                pov++ ;
            }
            if(nums[i] < 0){
                neg++;
            }
        }
        return Math.max(pov, neg) ;
    }
}