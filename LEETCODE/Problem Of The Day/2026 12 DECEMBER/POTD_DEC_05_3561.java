class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for(char ch: s.toCharArray()){
            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                char ch2 = st.peek();
                int val = Math.abs(ch-ch2);
                if(val == 1 || val == 25){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
        }
        StringBuilder str = new StringBuilder();

        while(st.size()>0){
            str.append(st.pop());
        }

        return str.reverse().toString();
    }
}