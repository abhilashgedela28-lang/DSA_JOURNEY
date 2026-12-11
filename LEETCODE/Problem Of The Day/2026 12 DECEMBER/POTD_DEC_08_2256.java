class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 1){
            return 0;
        }
        long[] pre = new long[n];
        long[] suf = new long[n];
        pre[0] = nums[0];
        for(int i = 1;i < n;i++){
            pre[i] = pre[i-1]+nums[i];
        }
        suf[n-1] = nums[n-1];
        for(int i = n-2;i > -1;i--){
            suf[i] = suf[i+1] + nums[i];
        }
        System.out.println(Arrays.toString(pre));
        System.out.println(Arrays.toString(suf));
        long min = Integer.MAX_VALUE;
        int index = -1;
        for(int i = 0;i<n-1;i++){
            long val = Math.abs(pre[i]/(i+1) - suf[(i+1)%n]/(n-i-1));
            if(min > val){
                min = val;
                index = i;
            }
        }
        if(pre[n-1]/(n) < min){
            return n-1;
        }
        return index;
    }
}