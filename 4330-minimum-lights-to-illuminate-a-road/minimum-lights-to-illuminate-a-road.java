class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int cover = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {
            cover += diff[i];

            if (cover == 0 && i > extraRight) {
                ans++;
                extraRight = Math.min(n - 1, i + 2);
            }
        }

        return ans;
    }
}