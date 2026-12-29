class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length ;
     int[] pref = new int[n + 1] ;
     pref[0] = 0 ;
     for(int i= 1;i <= n;i++){
        pref[i] = arr[i - 1] ^ pref[i - 1] ;
     }    
     int ans = 0 ;
     for(int i=0;i<=n;i++){
        for(int k = i+1;k<=n;k++){
            if(pref[i] == pref[k]){
                ans+= k - i - 1 ;
            }
        }
     }
     return ans ;
    }
}