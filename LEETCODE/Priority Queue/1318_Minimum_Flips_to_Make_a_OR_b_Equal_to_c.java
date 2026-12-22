class Solution {
    public int minFlips(int a, int b, int c) {
        int ans = 0;
        for(int i = 0;i<32;i++){
            int abit = (a & (1<<i)) == 0?0:1;
            int bbit = (b & (1<<i)) == 0?0:1;
            int cbit = (c & (1<<i)) == 0?0:1;
            int val = abit | bbit;
            if(val != cbit){
                if(cbit == 1){
                    ans += 1;
                }
                else{
                    if(abit == 1 && bbit == 1){
                        ans += 2;
                    }
                    else{
                        ans += 1;
                    }
                }
            }
        }
        return ans;
    }
}