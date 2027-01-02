import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> hm = new HashMap<>();
        int[] res = new int[k];

        for (int n : nums) {
            hm.put(n, hm.getOrDefault(n, 0) + 1);
        }

        List<Integer> keys = new ArrayList<>(hm.keySet());
        keys.sort((a, b) -> hm.get(b) - hm.get(a));

        for (int i = 0; i < k; i++) {
            res[i] = keys.get(i);
        }

        return res;

    }
}
