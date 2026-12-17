
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            left[i] = diff[i] == diff[i - 1] ? left[i - 1] + 1 : 1;
        }

        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            right[i] = diff[i] == diff[i + 1] ? right[i + 1] + 1 : 1;
        }

        int[] start = new int[n];
        int[] end = new int[n];

        start[n - 1] = 1;
        end[0] = 1;

        for (int i = n - 2; i >= 0; i--) {
            start[i] = (i == n - 2 || diff[i] != diff[i + 1])
                    ? 2 : start[i + 1] + 1;
        }

        for (int i = 1; i < n; i++) {
            end[i] = (i == 1 || diff[i - 1] != diff[i - 2])
                    ? 2 : end[i - 1] + 1;
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, end[i]);

            if (i + 1 < n) {
                ans = Math.max(ans, 1 + start[i + 1]);
            }

            if (i > 0) {
                ans = Math.max(ans, 1 + end[i - 1]);
            }

            if (i > 0 && i < n - 1) {
                int delta = nums[i + 1] - nums[i - 1];

                if (delta % 2 == 0) {
                    int d = delta / 2;

                    int l = 0;
                    int r = 0;

                    if (i >= 2 && diff[i - 2] == d) {
                        l = left[i - 2];
                    }

                    if (i + 1 < n - 1 && diff[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + r + 3);
                }
            }
        }

        return Math.min(ans, n);
    }
}
