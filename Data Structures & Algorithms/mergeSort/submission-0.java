// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        divide(pairs, 0, pairs.size() -1);
        return pairs;
    }

    private void divide(List<Pair> list, int start, int end) {
        if (end-start < 1) {
            return;
        }
        int mid = start + (end - start)/2;
        divide(list, start, mid);
        divide(list, mid + 1, end);

        merge(list, start, mid, end);
    }   

    private void merge(List<Pair> list, int start, int mid, int end) {
        List<Pair> left = new ArrayList<Pair>(list.subList(start, mid + 1));
        List<Pair> right = new ArrayList<Pair>(list.subList(mid + 1, end + 1));

        int idx = start;
        int rIdx = 0;
        int lIdx = 0;
        while (rIdx < right.size() && lIdx < left.size()) {
            if(left.get(lIdx).key <= right.get(rIdx).key){
                list.set(idx++, left.get(lIdx++));
            } else {
                list.set(idx++, right.get(rIdx++));
            }
        }

        while (rIdx < right.size()) {
            list.set(idx++, right.get(rIdx++));
        }
        while (lIdx < left.size()){
            list.set(idx++, left.get(lIdx++));
        }
    }
}
