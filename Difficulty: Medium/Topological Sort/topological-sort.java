class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size() ;
        Stack<Integer> st = new Stack<>() ;
        boolean[] visit = new boolean[n] ;
        
        for(int i=0;i<n;i++){
            if(!visit[i]){
                dfs(i, adj, visit, st ) ;
            }
        }
        ArrayList<Integer> res = new ArrayList<>() ;
        while(!st.isEmpty()){
            res.add(st.pop()) ;
        }
        return res ;
    }
    public void dfs(int i ,ArrayList<ArrayList<Integer>> adj ,boolean[] visit, Stack st ){
    
        visit[i] = true ;
        
        for(int c : adj.get(i)){
            if(!visit[c]){
                dfs(c, adj, visit, st) ;
            }
        }
        st.push(i) ;
    }
}