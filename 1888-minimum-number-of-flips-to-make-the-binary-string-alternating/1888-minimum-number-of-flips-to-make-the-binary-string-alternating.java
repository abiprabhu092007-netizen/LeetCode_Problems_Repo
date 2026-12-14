class Solution {
    public int minFlips(String s) {
        int n = s.length();
        String str = s + s;
        int ans = n;
        int diff1 = 0, diff2 = 0;

        for (int i = 0; i < 2 * n; i++) {
            char expected1 = (i % 2 == 0) ? '0' : '1';
            char expected2 = (i % 2 == 0) ? '1' : '0';

            if (str.charAt(i) != expected1) diff1++;
            if (str.charAt(i) != expected2) diff2++;

            if (i >= n) {
                char old1 = ((i - n) % 2 == 0) ? '0' : '1';
                char old2 = ((i - n) % 2 == 0) ? '1' : '0';

                if (str.charAt(i - n) != old1) diff1--;
                if (str.charAt(i - n) != old2) diff2--;
            }

            if (i >= n - 1) {
                ans = Math.min(ans, Math.min(diff1, diff2));
            }
        }
        return ans;
    }
}