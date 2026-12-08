class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer,Integer> set = new HashMap<>() ;
        for(int num : arr1){
            set.put(num, set.getOrDefault(num, 0) + 1) ;
        }
        int[] ans = new int[arr1.length] ;
        int idx = 0 ;
        for(int num : arr2){
            int freq = set.getOrDefault(num, 0) ;
            for(int c = 0 ;c < freq;c++){
                ans[idx++] = num ;
            }
            set.remove(num) ;
        }
        List<Integer> remaining = new ArrayList<>(set.keySet()) ;
        Collections.sort(remaining) ;
        for(int num : remaining){
            int freq = set.get(num);
            for(int c = 0 ; c < freq;c++){
                ans[idx++] = num ;
            }
        }
        return ans ;
    }
}