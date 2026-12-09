class Solution {
public boolean matchReplacement(String s, String sub, char[][] mappings) {

    boolean[][] map = new boolean[128][128];
    for (char[] m : mappings) {
        map[m[0]][m[1]] = true;
    }
    int n = s.length();
    int m = sub.length();
    for (int start = 0; start <= n - m; start++) {
        boolean valid = true;
        for (int col = 0; col < m; col++) {
            char a = sub.charAt(col);
            char b = s.charAt(start + col);
            if (a != b && !map[a][b]) {
                valid = false;
                break;
            }
        }
        if (valid) {
            return true;
        }
    }
    return false;
}

}