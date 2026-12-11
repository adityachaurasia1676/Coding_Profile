class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>() ;
        back(list, new StringBuilder(), 0 , 0 , n) ;
        return list ;
    }
    public void back(List<String> list,StringBuilder current,int open, int close, int n){
        if(current.length() == 2 * n){
            list.add(current.toString()) ;
            return ;
        }
        if(open < n){
            current.append('(') ;
            back(list,current, open + 1, close, n) ;
            current.deleteCharAt(current.length() - 1) ;
        }
        if(close < open){
            current.append(')') ;
            back(list, current, open , close + 1 , n) ;
            current.deleteCharAt(current.length() - 1) ;
        }
    }
}