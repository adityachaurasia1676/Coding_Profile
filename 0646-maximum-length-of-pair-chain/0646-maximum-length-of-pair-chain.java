class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,(a, b) -> Integer.compare(a[1],b[1])) ;
        int min = Integer.MIN_VALUE ;
        int count = 0 ;
        for(int[] val : pairs){
            if(val[0] > min){
                count++ ;
                min = val[1] ;
            }
        }
        return count ;
    }
}