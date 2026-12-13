class Solution {
    public String smallestSubsequence(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        HashSet<Character> set = new HashSet<>();
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++){
            map.put(s.charAt(i),i);
        }

        for(int i = 0;i <s.length() ; i++){
            char ch = s.charAt(i);

            if(set.contains(ch)){
                continue;
            }
            while(st.size() > 0 && st.peek() > ch && map.get(st.peek()) > i){
                set.remove(st.peek());
                st.pop();
            }
            st.push(ch);
            set.add(ch);
        }

        StringBuilder ans = new StringBuilder();
        while(st.size() > 0){
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}