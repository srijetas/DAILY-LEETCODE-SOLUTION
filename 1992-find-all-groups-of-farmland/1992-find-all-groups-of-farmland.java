class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {

                if (land[row][col] == 1) {

                    int r = row;
                    int c = col;

                    while (r + 1 < m && land[r + 1][col] == 1) {
                        r++;
                    }

                    while (c + 1 < n && land[row][c + 1] == 1) {
                        c++;
                    }

                    ans.add(new int[]{row, col, r, c});

                    for (int i = row; i <= r; i++) {
                        for (int j = col; j <= c; j++) {
                            land[i][j] = 0;
                        }
                    }
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}