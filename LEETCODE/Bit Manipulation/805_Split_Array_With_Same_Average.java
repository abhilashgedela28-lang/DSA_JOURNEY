class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length, total = 0;
        for (int x : nums) total += x;

        int m = n / 2, r = n - m;
        Set<Integer> set = new HashSet<>();

        
        for (int i = 1; i < (1 << m); i++) {
            int sub = 0;
            for (int j = 0; j < m; j++) {
                if ((i & (1 << j)) != 0) sub += nums[j] * n - total;
            }
            if (sub == 0) return true;
            set.add(sub);
        }

     
        for (int i = 1; i < (1 << r) - 1; i++) {
            int sub = 0;
            for (int j = 0; j < r; j++) {
                if ((i & (1 << j)) != 0) sub += nums[m + j] * n - total;
            }
            if (sub == 0 || set.contains(-sub)) return true;
        }
        return false;
    }
}