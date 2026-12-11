class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int without = 0;
        int with = 0;

        for (int j = 0; j < t.length(); j++) {

            if (with < s.length() && s.charAt(with) == t.charAt(j)) {
                with++;
            }

            with = Math.max(with, without + 1);

            if (without < s.length() && s.charAt(without) == t.charAt(j)) {
                without++;
            }

            if (with >= s.length()) {
                return true;
            }
        }

        return false;
    }
}