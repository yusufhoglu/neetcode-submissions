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
        divide(pairs, 0, pairs.size() - 1);
        return pairs;
    }

    private void divide(List<Pair> pairs, int start, int end) {
        if (end - start < 1) {
            return;
        }
        
        int mid = start + (end-start)/2;

        divide(pairs, start, mid);
        divide(pairs, mid + 1, end);

        merge(pairs, start, mid, end);
    }

    private void merge(List<Pair> pairs, int start, int mid, int end) {
        List<Pair> left = new ArrayList<Pair>(pairs.subList(start, mid + 1));
        List<Pair> right = new ArrayList<Pair>(pairs.subList(mid + 1, end + 1));

        int lIdx = 0;
        int rIdx = 0;
        int idx = start;

        while (lIdx < left.size() && rIdx < right.size()) {
            if (left.get(lIdx).key <= right.get(rIdx).key) {
                pairs.set(idx++, left.get(lIdx++));
            } else {
                pairs.set(idx++, right.get(rIdx++));
            }
        }

        while (lIdx < left.size()) {
            pairs.set(idx++, left.get(lIdx++));
        }
        while (rIdx < right.size()) {
            pairs.set(idx++, right.get(rIdx++));
        }
    }
}
