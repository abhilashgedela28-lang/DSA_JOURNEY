class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        Stack<Integer> st = new Stack<>();
        st.push(nums2[n-1]);
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        
        for(int i = n-2 ; i>-1 ; i--){
            while(!st.empty() && nums2[i] >= st.peek()){
                st.pop();
            }

            if(!st.empty()){
                ans[i] = st.peek();
            }
            st.push(nums2[i]);
        }
        int count = 0;
        int[] arr = new int[nums1.length];
        for(int i = 0;i<nums1.length;i++){
            for(int j = 0;j<n;j++){
                if(nums1[i] == nums2[j]){
                    arr[count++] = ans[j];
                }
            }
        }
        return arr;

    }
}