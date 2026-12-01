class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0;
        int minP = Integer.MAX_VALUE;

        for (int[] item : items) {
            maxF = Math.max(maxF, item[0]);
            minP = Math.min(minP, item[1]);
        }

        int[] freq = new int[maxF + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int f = 1; f <= maxF; f++) {
            for (int j = f * 2; j <= maxF; j += f) {
                freq[f] += freq[j];
            }
        }

        items = java.util.Arrays.copyOf(items, n);
        java.util.Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long ans = 0;

        for (int[] item : items) {
            int price = item[1];
            int factor = item[0];

            if (price > 2L * minP) {
                break;
            }

            long cnt = freq[factor] - 1;
            long take = Math.min(cnt, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        ans += remaining / minP;

        return (int) ans;
    }
}