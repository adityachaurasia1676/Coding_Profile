class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int ans = 0 ;
        if(nums2.length % 2 == 1){
            for(int val2 : nums1){
                ans ^= val2 ;
            }
        }
        if(nums1.length % 2 == 1){
            for(int val1 : nums2){
                ans ^= val1 ;
            }
        }
        
        return ans ;
    }
}