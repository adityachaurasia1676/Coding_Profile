class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1 ; int high = Integer.MAX_VALUE ;int ans = Integer.MAX_VALUE ;

        return finish(low, high, ans, h, piles) ;
        // return ans ;
    }
    public int finish(int low, int high, int ans,int h, int[] piles){
        if(low > high){
            return ans ;
        }
        int rate = low + (high - low) / 2 ;
        int totalHours = 0 ;
        
        for(int pile : piles){
            totalHours += (pile + rate - 1L) / rate ;
        }

        if(totalHours <= h){
            return finish(low, rate - 1 , rate, h, piles) ;
        }else{
            return finish(rate + 1, high, ans, h, piles) ;
        }
    }
}

// int n = piles.length;
//         int s = 1, e = Integer.MAX_VALUE , ans = Integer.MAX_VALUE ;
//         while(s <= e){
//             int totalHours = 0; 
//             int rate = s + (e - s) / 2 ;
//             for (int i = 0; i < n; i++) { 
//                 int hours= (int) Math.ceil((double) piles[i] / (double) rate);
//                 totalHours += hours ;
//             }
//             if (totalHours <= h){
//                 ans = rate ;
//                 e = rate - 1 ;
//             } else s = rate + 1 ;
//         }
//         return ans ;