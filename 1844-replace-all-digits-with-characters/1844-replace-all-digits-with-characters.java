class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int index = 1; index < arr.length; index += 2) {
            arr[index] = (char) (arr[index - 1] + (arr[index] - '0'));
        }

        return new String(arr);
    }
}