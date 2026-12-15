
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();
        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {
                    int minRow = i;
                    int minCol = j;
                    int maxRow = i;
                    int maxCol = j;

                    Stack<int[]> stack = new Stack<>();

                    stack.push(new int[]{i, j});
                    land[i][j] = 0; 
                    while (!stack.isEmpty()) {
                        int[] current = stack.pop();
                        int r = current[0];
                        int c = current[1];

                        minRow = Math.min(minRow, r);
                        minCol = Math.min(minCol, c);
                        maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);

                        for (int[] dir : directions) {

                            int nr = r + dir[0];
                            int nc = c + dir[1];

                            if (nr >= 0 && nr < m &&
                                nc >= 0 && nc < n &&
                                land[nr][nc] == 1) {

                                stack.push(new int[]{nr, nc});
                                land[nr][nc] = 0;
                            }
                        }
                    }

                    result.add(new int[]{
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
