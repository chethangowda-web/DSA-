class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        // Regular pyramids
        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i + 1 < m && j - 1 >= 0 && j + 1 < n) {

                        dp[i][j] += Math.min(
                            dp[i + 1][j - 1],
                            Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        // Reset DP
        dp = new int[m][n];

        // Inverted pyramids
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i - 1 >= 0 && j - 1 >= 0 && j + 1 < n) {

                        dp[i][j] += Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i - 1][j], dp[i - 1][j + 1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}