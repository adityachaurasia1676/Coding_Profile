class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>() ;
        for(int[] edg : edges){
            for(int node : edg){
                map.put(node, map.getOrDefault(node, 0) + 1 );
            }
        }
        int cent = -1 ;
        int max = 0 ;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                cent = entry.getKey();
            }
        }
        return cent ;
    }
}