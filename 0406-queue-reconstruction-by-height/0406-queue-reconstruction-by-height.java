class Solution {
    public int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, (a, b) -> a[0] != b[0]
            ? Integer.compare(a[0], b[0])
            : Integer.compare(b[1], a[1]));
        int n = people.length ;
        int[][] ans = new int[n][2] ;
        for(int[] row : ans){
            Arrays.fill(row, -1) ;
        }

        for(int i=0;i<n;i++){
            int count = people[i][1] ;
            int value = people[i][0] ;
            int[] curr = new int[]{value, count} ; 
            int j = 0 ;
            while(j < n){
                if(ans[j][0] == -1){
                    if(count == 0){
                        ans[j]  = curr ;
                        break ;
                    }
                    count -- ;
                }
                j++ ;
            }
        }
        return ans ;
    }
}