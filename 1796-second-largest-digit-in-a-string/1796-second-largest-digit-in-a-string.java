class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> arr = new ArrayList<>() ;
        for(int i = 0;i<s.length() ;i++){
            char ch = s.charAt(i) ;
            if(Character.isDigit(ch)){
                int val = ch - '0' ;
                arr.add(val) ;
            }else{
                continue ;
            }
        }
        List<Integer> list =  arr.stream().sorted().distinct().toList() ;

        if(list.size() < 2){
            return -1 ;
        }
        return list.get(list.size() - 2) ;
    }
}