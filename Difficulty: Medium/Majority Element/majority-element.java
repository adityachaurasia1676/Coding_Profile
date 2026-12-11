class Solution {
    int majorityElement(int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>() ;
        int res = arr.length / 2 ;
        
        for(int x : arr){
            int count = map.getOrDefault(x, 0) + 1 ;
            if(count > res){
                return x ;
            }
            map.put(x, count) ;
        }
        return -1 ;
    }
}