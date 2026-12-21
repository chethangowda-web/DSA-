
import java.util.*;

class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        memo = new Boolean[41][41][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int offset = 1000;

        if (memo[i][j][diff + offset] != null) {
            return memo[i][j][diff + offset];
        }

        boolean result = false;

        // Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        // Process digits in s2
        if (!result && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // s1 has extra wildcard characters
        if (!result && diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, diff - 1);
        }

        // s2 has extra wildcard characters
        if (!result && diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // Both sides have letters and no wildcard difference
        if (!result && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo[i][j][diff + offset] = result;
        return result;
    }
}
