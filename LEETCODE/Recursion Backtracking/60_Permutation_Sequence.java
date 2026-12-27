class Solution {
    int limit;
    String ans;
    public String getPermutation(int n, int k) {
        ans = "";
        limit = 0;
        List<Character> list = new ArrayList<>();
        for(int i = 0;i<n;i++){
            list.add((char)('0'+(i+1)));
        }
        for(int i = 0;i<list.size();i++){
            func(1,k,list,""+list.get(i));
            if(ans != ""){
                return ans;
            }
        }
        return "";
    }

    public void func(int n,int k,List<Character> list,String str){
        if(n >= list.size()){
            limit++;
            if(limit == k){
                ans += str;
            }
            return ;
        }
        for(int i = 0;i<list.size();i++){
            char ch = list.get(i);
            if(str.indexOf(ch) < 0){
                func(n+1,k,list,str + ch);
            }
        }
    }
}