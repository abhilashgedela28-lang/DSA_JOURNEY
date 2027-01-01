class Solution {
    public int maximalRectangle(char[][] mat) {
        int ans = 0;
        int[][] matrix = new int[mat.length][mat[0].length];
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0; j<matrix[i].length;j++){
                matrix[i][j] = (mat[i][j] == '0')?0:1;
            }
        }

        for(int i = 0;i<matrix.length;i++){
            if(i != 0){
                for(int ele = 0;ele<matrix[i].length;ele++){
                    if(matrix[i][ele] != 0){
                        matrix[i][ele] += matrix[i-1][ele];
                    }
                }
            }
            int[] ns = NSE(matrix[i],matrix[i].length);
            int[] ps = PSE(matrix[i],matrix[i].length);
            // System.out.println(Arrays.toString(ns));
            // System.out.println(Arrays.toString(ps));


            for(int k = 0;k<matrix[i].length;k++){
                int val = (ns[k] - ps[k] -1)*matrix[i][k];
                ans = Math.max(ans,val);
            }
            // System.out.println(ans);
        }
        return ans;
    }

    public int[] PSE(int[] sam,int n){
        int[] arr = new int[n];
        Arrays.fill(arr,-1);

        Stack<Integer> st = new Stack<>();
        st.push(0);
        for(int i = 1;i<n;i++){
            while(!st.empty() && sam[i] <= sam[st.peek()]){
                st.pop();
            }
            if(st.empty()){
                arr[i] = -1;
            }
            else{
                arr[i] = st.peek();
            }
            st.push(i);
        }
        return arr;
    }

    public int[] NSE(int[] sam, int n){
        int[] arr = new int[n];
        Arrays.fill(arr,n);

        Stack<Integer> st = new Stack<>();
        st.push(n-1);
        for(int i = n-2; i >= 0; i-- ){
            while(!st.empty() && sam[i] <= sam[st.peek()]){
                st.pop();
            }
            if(!st.empty()){
                arr[i] = st.peek();
            }
            st.push(i);
        }
        return arr;
    }
}