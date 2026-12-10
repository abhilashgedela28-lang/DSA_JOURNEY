class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int m = op.length;
        
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int i = 0; i< m;i++){
            int index = map.get(op[i][0]);
            nums[index] = op[i][1];
            map.remove(op[i][0]);
            map.put(nums[index],index);
        }
        return nums;
    }
}