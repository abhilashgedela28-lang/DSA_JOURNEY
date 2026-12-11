class Solution {
    public int maxScore(int[] c, int k) {
        long total = 0;
        int n = c.length;
        for(int i = 0;i<n;i++){
            total += c[i];
        }
        long window = 0;
        int len = n-k;
        for(int i = 0;i<n-k;i++){
            window += c[i];
        }
        long ans = total - window;
        for(int i  = len;i < n;i++){
            window += c[i];
            window -= c[i-len];
            ans = Math.max(ans,total - window);
        }
        return (int)ans;
    }
}