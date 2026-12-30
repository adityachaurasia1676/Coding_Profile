class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> first =new HashSet<>() ;
        Set<String> second = new HashSet<>() ;

        for(int i = 0;i + 10 <= s.length();i++){
            String sub = s.substring(i, i+10) ;
            if(!first.add(sub)){
                second.add(sub) ;
            }
        }
        return new ArrayList<>(second) ;
    }
}