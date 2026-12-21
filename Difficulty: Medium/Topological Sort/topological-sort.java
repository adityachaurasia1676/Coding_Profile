class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size() ;
        int[] degree = new int[v] ;
        
        for(int i = 0;i < v;i++){
            for(int ver : adj.get(i)){
                degree[ver]++ ;
            }
        }
        Queue<Integer> q = new ArrayDeque<>() ;
        for(int i=0;i<v;i++){
            if(degree[i] == 0){
                q.offer(i) ;
            }
        }
        ArrayList<Integer> ans = new ArrayList<>() ;
        while(!q.isEmpty()){
            int cur = q.poll() ;
            ans.add(cur) ;
            for(int node : adj.get(cur)){
                degree[node]-- ;
                if(degree[node] == 0){
                    q.add(node) ;
                }
            }
        }
        return ans ;
    }
}