import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        // Pass 1: count how many times each string appears
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        // Pass 2: return the kth string with a frequency of 1
        for (String s : arr) {
            if (freq.get(s) == 1) {
                if (--k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}