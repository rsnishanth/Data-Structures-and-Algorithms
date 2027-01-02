import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> ls = new ArrayList<>();
        Map<String, Integer> hm = new HashMap<>();

        for (String str : strs) {

            char[] char_array = str.toCharArray();
            Arrays.sort(char_array);
            String sorted_str = new String(char_array);

            if (hm.containsKey(sorted_str)) {

                ls.get(hm.get(sorted_str)).add(str);

            } else {

                hm.put(sorted_str, ls.size());
                ls.add(new ArrayList<>(Arrays.asList(str)));

            }

        }

        return ls;
    }

}
