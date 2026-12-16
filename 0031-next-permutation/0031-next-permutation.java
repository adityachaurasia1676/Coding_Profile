class Solution {
    public void nextPermutation(int[] nums) {
        int idx = -1 ;
        int n = nums.length;
        
        for(int i = n - 2; i >=0;i--){
            if(nums[i] < nums[i + 1]){
                idx = i ;
                break ;
            }
        }
        if(idx != -1){
            for(int i = n - 1;i > idx;i--){
                if(nums[i] > nums[idx]){
                    swap(nums, idx , i) ;
                    break ;
                }
            }
        }
        reverse(nums, idx + 1, n - 1) ;
    }
    public void swap(int[] nums, int idx, int i){
        int temp = nums[idx] ;
        nums[idx] = nums[i] ;
        nums[i]  = temp ;            
    }
    public void reverse(int[] nums, int left, int right){
        while(left < right){
            swap(nums, left, right) ;
                left++ ;
                right-- ;
            }
        }
    }
