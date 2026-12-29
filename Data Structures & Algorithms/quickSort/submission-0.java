// Definition for a pair.
// class Pair {
//     int key;
//     String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> quickSort(List<Pair> pairs) {
        quickSortHelper(pairs, 0, pairs.size()-1);
        return pairs;
    }
    
    private void quickSortHelper(List<Pair> pairs, int start, int end) {
        if(end-start < 1) {
            return;
        }
        Pair pivot = pairs.get(end);
        int idx = start;
        for(int i = start; i < end; i++) {
            if (pairs.get(i).key < pivot.key) {
                Pair temp = pairs.get(i);
                pairs.set(i, pairs.get(idx));
                pairs.set(idx++, temp);
            }
        }
        //[left][pivot][right]
        pairs.set(end, pairs.get(idx));
        pairs.set(idx, pivot);

        quickSortHelper(pairs, start, idx -1);
        quickSortHelper(pairs, idx + 1, end);

    }
}
