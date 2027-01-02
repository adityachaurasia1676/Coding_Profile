class Solution {
    boolean twoSum(int arr[], int target) {
        HashSet<Integer> set = new HashSet<>() ;
        for(int val : arr){
            int tar = target - val ;
            if(set.contains(tar)){
                return true ;
            }
            set.add(val) ;
        }
        return false ;
    }
}