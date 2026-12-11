class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        Arrays.fill(prefix, -1);
        Arrays.fill(suffix, -1);

        // Step 1: Build prefix array
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            prefix[i] = j;
            j++;
        }

        // Already a subsequence
        if (prefix[n - 1] != -1) {
            return true;
        }

        // Step 2: Build suffix array
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            suffix[i] = j;
            j--;
        }

        // Step 3: Try replacing each character
        for (int i = 0; i < n; i++) {

            int left = (i == 0) ? -1 : prefix[i - 1];

            int right = (i == n - 1) ? m : suffix[i + 1];

            if (left != -1 || i == 0) {
                if (right != -1 || i == n - 1) {

                    if (left + 1 < right) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}