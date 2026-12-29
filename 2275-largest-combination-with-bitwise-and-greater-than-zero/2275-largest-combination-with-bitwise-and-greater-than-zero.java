class Solution {
    public int largestCombination(int[] candidates) {
        int res = 0 ;
        for(int i=0;i<=24;i++){
            int count = 0 ;
            for(int val : candidates){
                if(((val >> i) & 1) != 0){
                    count++ ;
                }
            }
            res = Math.max(res, count) ;
        }
        return res ;
    }
}