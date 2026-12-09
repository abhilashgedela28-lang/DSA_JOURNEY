class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        boolean flag = true;
        for(int i = 0;i<n-1;i++){
            if(heights[i] != heights[i+1]){
                flag = false;
            }
        }
        if(flag == true){
            return heights[0] * n;
        }
        int[] NS = NSE(heights,n);
        int[] PS = PSE(heights,n);
        int max = Integer.MIN_VALUE;
        System.out.println(Arrays.toString(NS));
        System.out.println(Arrays.toString(PS));
        for(int i = 0;i<n;i++){
            int val = (NS[i] - PS[i]-1 )*heights[i];
            // System.out.println(val);
            max = Math.max(val,max);
        }
        return max;
    }

    public int[] NSE(int[] heights,int n){
        int[] ans = new int[n];
        Arrays.fill(ans,n);
        Stack<Integer> st = new Stack<>();
        st.push(n-1);

        for(int i = n-2;i >=0;i--){
            while(!st.empty() && heights[i] <= heights[st.peek()]){
                st.pop();
            }
            if(!st.empty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }

    public int[] PSE(int[] heights,int n){
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for(int i = 1;i <n;i++){
            while(!st.empty() && heights[i] <= heights[st.peek()]){
                st.pop();
            }
            if(!st.empty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
}