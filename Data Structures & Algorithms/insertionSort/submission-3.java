// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    public List<List<Pair>> insertionSort(List<Pair> pairs) {
        ArrayList<List<Pair>> sortedList = new ArrayList<List<Pair>>();
        
        if (pairs.isEmpty()) {
            return sortedList;
        }
        sortedList.add(new ArrayList<>(pairs));
        for(int step = 1; step < pairs.size(); step++){
            Pair curr = pairs.get(step);
            int reduce = step - 1;
            while(reduce >= 0 && curr.key < pairs.get(reduce).key) {
                reduce--;
            }
            pairs.remove(step);
            pairs.add(reduce + 1, curr);
            sortedList.add(new ArrayList<>(pairs));
        }
        return sortedList;
    }
}