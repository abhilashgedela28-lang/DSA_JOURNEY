class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = 0;
        int prefix = 0;
        map.put(0,-1);
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 1){
                prefix += 1;
            }
            else{
                prefix -= 1;
            }
            if(map.containsKey(prefix)){
                ans = Math.max(ans,i-map.get(prefix)) ;
            }
            else{
                map.put(prefix,i);
            }
        }
        
        return ans;
    }
}