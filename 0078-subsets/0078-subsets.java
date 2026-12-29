class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length ;
        List<List<Integer>> res = new ArrayList<>() ;
        for(int i = 0;i<(1 << n);i++ ){
            List<Integer> list = new ArrayList<>() ;
            int temp = i ;
            int idx = 0 ;
            while(temp != 0){
                if((temp & 1) == 1){
                    list.add(nums[idx]) ;
                }
                temp>>=1 ;
                idx++ ;
            }
            res.add(list) ;
        }
        return res ;
    }
}