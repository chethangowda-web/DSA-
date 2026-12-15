
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();

        int rows = land.length;
        int cols = land[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // Found the top-left corner of farmland
                if (land[i][j] == 1) {

                    // Find the right boundary
                    int right = j;
                    while (right + 1 < cols &&
                           land[i][right + 1] == 1) {
                        right++;
                    }

                    // Find the bottom boundary
                    int bottom = i;
                    while (bottom + 1 < rows &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    // Store top-left and bottom-right coordinates
                    result.add(new int[]{i, j, bottom, right});

                    // Mark this farmland as visited
                    for (int r = i; r <= bottom; r++) {
                        for (int c = j; c <= right; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
