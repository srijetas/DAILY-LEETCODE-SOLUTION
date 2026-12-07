class Solution {
public int minimumBuckets(String hamsters) {
char[] arr = hamsters.toCharArray();
int count = 0;
int n = arr.length;

    for (int i = 0; i < n; i++) {
        if (arr[i] == 'H') {
            // Already has a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }
            // Place bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }
            // Place bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }
            // Impossible to feed
            else {
                return -1;
            }
        }
    }
    return count;
}

}