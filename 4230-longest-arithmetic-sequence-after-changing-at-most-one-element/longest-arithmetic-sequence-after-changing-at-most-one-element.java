class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] diff = new int[n];

        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        // Left DP: Longest arithmetic subarray ending at i
        int[] left = new int[n];
        Arrays.fill(left, 2);

        left[0] = 1;

        for (int i = 2; i < n; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Right DP: Longest arithmetic subarray starting at i
        int[] right = new int[n];
        Arrays.fill(right, 2);

        right[n - 1] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (diff[i + 1] == diff[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 3;

        for (int i = 0; i < n; i++) {

            ans = Math.max(ans, Math.max(left[i], right[i]));

            // Change current element to extend left sequence
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Change current element to extend right sequence
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Change current element to connect both sides
            if (i > 0 && i < n - 1) {

                int d = nums[i + 1] - nums[i - 1];

                if (d % 2 == 0) {

                    d /= 2;

                    int len = 3;

                    if (i > 1 && d == diff[i - 1]) {
                        len += left[i - 1] - 1;
                    }

                    if (i < n - 2 && d == diff[i + 2]) {
                        len += right[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}