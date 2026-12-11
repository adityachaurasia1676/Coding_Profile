
import java.util.stream.Collectors;
class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        // code here
        ArrayList<Integer> list = new ArrayList<>() ;
        for(int i : a){
            list.add(i) ;
        }
        for(int j : b){
            list.add(j) ;
        }
        return list.stream()
            .distinct()
            .sorted()
            .collect(Collectors.toCollection(ArrayList::new));
    }
}

// import java.util.*;

// class Solution {
//     public static ArrayList<Integer> findUnion(int a[], int b[]) {
//         ArrayList<Integer> list = new ArrayList<>();

//         for (int i : a) {
//             list.add(i);
//         }
//         for (int j : b) {
//             list.add(j);
//         }

//         return list.stream()
//                   .distinct()
//                   .sorted()
//                   .collect(Collectors.toCollection(ArrayList::new));
//     }
// }