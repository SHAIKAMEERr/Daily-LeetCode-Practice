class Solution {
    // Memoization table: i (0..40), j (0..40), diff (-1000..1000 shifted by +1000)
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        // Max consecutive digits is 3 (max value 999), so diff stays within [-1000, 1000]
        this.memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Base case: both strings reached the end
        if (i == n && j == m) {
            return diff == 0;
        }

        // Return cached result if already computed
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> try forming 1 to 3-digit numbers and add to diff
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        } 
        // Case 2: s2[j] is a digit -> try forming 1 to 3-digit numbers and subtract from diff
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        } 
        // Case 3: Neither is a digit, and s1 currently has a wildcard surplus (diff > 0)
        else if (diff > 0) {
            if (j < m) {
                res = dfs(i, j + 1, diff - 1);
            }
        } 
        // Case 4: Neither is a digit, and s2 currently has a wildcard surplus (diff < 0)
        else if (diff < 0) {
            if (i < n) {
                res = dfs(i + 1, j, diff + 1);
            }
        } 
        // Case 5: diff == 0 and both characters are letters -> they must match
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
