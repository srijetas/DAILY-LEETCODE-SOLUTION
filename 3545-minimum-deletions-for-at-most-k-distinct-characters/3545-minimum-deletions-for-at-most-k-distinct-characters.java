class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int distinct = 0;

        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] arr = new int[distinct];
        int index = 0;

        for (int count : freq) {
            if (count > 0) {
                arr[index++] = count;
            }
        }

        java.util.Arrays.sort(arr);

        int ans = 0;
        int remove = distinct - k;

        for (int i = 0; i < remove; i++) {
            ans += arr[i];
        }

        return ans;
    }
}