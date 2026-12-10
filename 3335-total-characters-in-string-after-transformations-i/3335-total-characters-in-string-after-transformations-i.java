class Solution {
    public int lengthAfterTransformations(String s, int t) {
        int mod = 1000000007;

        long[] freq = new long[26];

        for (char c : s.toCharArray()){
            freq[c - 'a']++;
        }

        for (int i = 0; i < t; i++){
            long[] next = new long[26];

            for (int j = 0; j < 26; j++){
                if (j == 25){
                    next[0] = (next[0] + freq[j]) % mod;
                    next[1] = (next[1] + freq[j]) % mod;
                }
                 else{
                    next[j + 1] = (next[j + 1] + freq[j]) % mod;
                }
            }

            freq = next;
        }

        long ans = 0;

        for (long x : freq){
            ans = (ans + x) % mod;
        }

        return (int) ans;
    }
}