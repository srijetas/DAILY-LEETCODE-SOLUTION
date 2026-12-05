class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (ans.length() > 0) {
                char last = ans.charAt(ans.length() - 1);

                if (Math.abs(last - c) == 1 ||
                    Math.abs(last - c) == 25) {

                    ans.deleteCharAt(ans.length() - 1);
                } else {
                    ans.append(c);
                }

            } else {
                ans.append(c);
            }
        }

        return ans.toString();
    }
}