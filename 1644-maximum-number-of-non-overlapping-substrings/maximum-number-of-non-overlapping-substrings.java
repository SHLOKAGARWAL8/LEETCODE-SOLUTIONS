
class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int[] first = new int[26];
        int[] last = new int[26];

        Arrays.fill(first, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            if (first[c] == -1) {
                first[c] = i;
            }

            last[c] = i;
        }

        List<int[]> intervals = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            if (first[i] == -1) {
                continue;
            }

            int left = first[i];
            int right = last[i];
            boolean valid = true;

            for (int j = left; j <= right; j++) {
                int c = s.charAt(j) - 'a';

                if (first[c] < left) {
                    valid = false;
                    break;
                }

                right = Math.max(right, last[c]);
            }

            if (valid) {
                intervals.add(new int[]{left, right});
            }
        }

        intervals.sort((a, b) -> a[1] - b[1]);

        List<String> ans = new ArrayList<>();
        int end = -1;

        for (int[] interval : intervals) {
            if (interval[0] > end) {
                ans.add(s.substring(interval[0], interval[1] + 1));
                end = interval[1];
            }
        }

        return ans;
    }
}
