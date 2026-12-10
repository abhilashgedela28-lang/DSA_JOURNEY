class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        int[] ans = new int[n];
        for(int i = n-1;i > -1;i--){
            st.push(nums[i]);
        }
        for(int i = n-1;i>-1;i--){
            while(!st.empty() && nums[i] >= st.peek()){
                st.pop();
            }
            if(!st.empty()){
                ans[i] = st.peek();
            }
            else{
                ans[i] = -1;
            }
            st.push(nums[i]);
        }
        return ans;
    }
}