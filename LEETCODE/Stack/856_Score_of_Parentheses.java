class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        int ans = 0;
        for(char  ch: s.toCharArray()){
            int val = 0;
            if(ch == '('){
                st.push(0);
            }
            else{
                while(st.peek() != 0){
                    val += st.pop();
                }
                val = Math.max(2*val,1);
                st.pop();
                st.push(val);
            }
        }

        while(st.size() > 0){
            ans += st.pop();
        }

        return ans;
    }
}