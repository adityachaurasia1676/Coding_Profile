class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>() ;
        for(int x : bulbs){
            map.put(x, map.getOrDefault(x,0) + 1) ;
        }
        List<Integer> res = new ArrayList<>() ;
        for(int bulb : map.keySet()){
            if(map.get(bulb) % 2 == 1){
                res.add(bulb) ;
            }
        }
        Collections.sort(res) ;
        return res ;
    }
}