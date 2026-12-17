class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for(char ch: s.toCharArray()){
            int flag = -1;
            while(!st.empty() && ch == st.peek()){
                flag = 1;
                st.pop();
            }
            if(flag == -1){
                st.push(ch);
            }
            //st.push(ch);
        }

        StringBuilder ans = new StringBuilder();
        while(st.size() > 0){
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
    
}