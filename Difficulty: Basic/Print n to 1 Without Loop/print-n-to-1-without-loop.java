class Solution {
    public void printNos(int n) {
        // code here
        print(n) ;
    }
    public void print(int i){
        if(i < 1){
            return ;
        }
        System.out.print(i) ;
        if(i > 1){
            System.out.print(" ") ;
        }
        print(i - 1) ;
    }
}