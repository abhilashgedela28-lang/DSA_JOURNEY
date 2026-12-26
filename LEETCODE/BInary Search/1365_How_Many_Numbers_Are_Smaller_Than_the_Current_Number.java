class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] temp = new int[nums.length];
        int[] ans = new int[nums.length];
        for(int i =0;i<nums.length;i++){
            temp[i] = nums[i];
        }
        Arrays.sort(temp);
        for(int i = 0;i<nums.length;i++){
            int ele = nums[i];
            int low = 0;
            int high = nums.length-1;
            while(low <= high){
                int mid = low + (high - low)/2;
                if(temp[mid] >= ele){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            
            ans[i] = low;
        }
        return ans;
    }
}