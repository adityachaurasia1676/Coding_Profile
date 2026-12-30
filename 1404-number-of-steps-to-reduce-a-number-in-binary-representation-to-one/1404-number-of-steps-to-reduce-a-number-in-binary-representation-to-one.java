class Solution {
    public int numSteps(String s) {
        int count = 0 ;
        StringBuilder str = new StringBuilder(s) ;
        
        while(str.length() > 1){
            int last = str.length() - 1 ;
            if(str.charAt(last) == '0'){
                str.deleteCharAt(last) ;
            }else{
                int i = last ;
                while(i >= 0 && str.charAt(i) == '1'){
                    str.setCharAt(i, '0') ;
                    i-- ;
                }
                if(i >= 0){
                    str.setCharAt(i, '1') ;
                }else{
                    str.insert(0, '1') ;
                }
            }
            count++ ;
        }
        return count++ ;
    }
}