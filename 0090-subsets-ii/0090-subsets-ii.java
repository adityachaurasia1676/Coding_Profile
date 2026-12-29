class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums) ;
        List<List<Integer>> res = new ArrayList<>() ;
        HashSet<List<Integer>> map = new HashSet<>() ;
        int n = nums.length ;
        for(int i=0;i<(1 << n);i++){
            List<Integer> list = new ArrayList<>() ;
            int idx = 0 ;
            int temp = i ;
            while(temp != 0){
                if((temp & 1) == 1){
                    list.add(nums[idx]) ;
                }
                temp >>=1 ;
                idx++ ;
            }
            if(map.add(list)){
                res.add(list) ;
            }
        }
        return res ;
    }
}