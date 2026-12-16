class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] end = new int[n];
        int[] start = new int[n];

        end[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                end[i] = end[i - 1] + 1;
            } else {
                end[i] = 1;
            }
            ans = Math.max(ans, end[i]);
        }

        start[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                start[i] = start[i + 1] + 1;
            } else {
                start[i] = 1;
            }
        }

        for (int i = 0; i < n; i++) {
            // Extend left run into index i by changing nums[i]
            if (i > 0) {
                ans = Math.max(ans, end[i - 1] + 1);
            }
            // Extend right run backward into index i by changing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, start[i + 1] + 1);
            }
            // Bridge left and right runs across index i if compatible
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, end[i - 1] + 1 + start[i + 1]);
            }
        }

        return ans;
    }
}