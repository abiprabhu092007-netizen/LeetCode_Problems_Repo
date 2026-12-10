class Solution {
    public long maxScore(int[] nums){
        int n = nums.length;
        long ans = 0;

        for (int i = 0; i < n; i++){
            long gcd = 0;
            long lcm = 1;

            for (int j = 0; j < n; j++){
                if (i == j) continue;

                gcd = gcd(gcd, nums[j]);
                lcm = lcm(lcm, nums[j]);
            }

            long score = gcd * lcm;
            ans = Math.max(ans, score);
        }

        long gcd = 0;
        long lcm = 1;

        for (int num : nums){
            gcd = gcd(gcd, num);
            lcm = lcm(lcm, num);
        }

        ans = Math.max(ans, gcd * lcm);

        return ans;
    }

    private long gcd(long a, long b){
        while (b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b){
        if (a == 0 || b == 0) return 0;
        return a / gcd(a, b) * b;
    }
}