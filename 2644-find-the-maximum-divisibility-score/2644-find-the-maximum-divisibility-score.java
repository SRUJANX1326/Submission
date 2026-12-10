class Solution {
    public int maxDivScore(int[] nums, int[] divisors) {
        int max_count = 0;
        int ans = Integer.MAX_VALUE;
        ;
        for (int x : divisors) {
            int count = 0;
            for (int y : nums) {
                if (y % x == 0)
                    count++;
            }
            if (count > max_count) {
                ans = x;
                max_count = count;
            } else if (count == max_count) {
                if (ans > x)
                    ans = x;
                
            }
        }
        return ans;
    }
}