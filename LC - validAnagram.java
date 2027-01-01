import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        int[] A = new int[26];

        if (t.length() != s.length()) {
            return false;
        } else {
            for (int i = 0; i < t.length(); i++) {
                A[t.charAt(i) - 'a']++;
                A[s.charAt(i) - 'a']--;
            }
        }

        for (int n : A) {
            if (n != 0) {
                return false;
            }
        }

        return true;
    }
}
