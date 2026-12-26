class Solution {
    public List<Integer> countSmaller(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        ans.add(0);
        int n = nums.length;
        temp.add(nums[n-1]);
        for(int i = n-2;i>=0;i--){
            int ele = nums[i];
            int low = 0;
            int high = temp.size()-1;
            while(low <= high){
                int mid = low + (high - low)/2;
                if(temp.get(mid) >= ele){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            temp.add(low,ele);
            ans.add(low);
        }
        Collections.reverse(ans);
        return ans;
    }
}