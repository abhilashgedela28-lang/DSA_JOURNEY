class Solution {
    List<String> ans;
    public List<String> letterCasePermutation(String s) {
        ans = new ArrayList<>();
        recursion(0,s,"");
        return ans;
    }

    public void recursion(int n, String s, String sub){
        if(n >= s.length()){
            ans.add(sub);
            return ;
        }

        char ch = s.charAt(n);
        if(ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z'){
            char ch2 = (char)(ch^' ');
            recursion(n+1,s,sub+ch2);
            recursion(n+1,s,sub+ch);
        }
        else{
            recursion(n+1,s,sub+ch);
        }
    }
}