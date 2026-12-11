class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        int dp0 = 0;
        int dp1 = 0;

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);

            int newDp0 = dp0;
            int newDp1 = dp1;

            if (dp0 < n && s.charAt(dp0) == c) {
                newDp0 = dp0 + 1;
            }

            if (dp1 < n && s.charAt(dp1) == c) {
                newDp1 = Math.max(newDp1, dp1 + 1);
            }

            if (dp0 < n) {
                newDp1 = Math.max(newDp1, dp0 + 1);
            }

            dp0 = newDp0;
            dp1 = newDp1;

            if (dp1 == n) {
                return true;
            }
        }

        return dp1 == n;
    }
}