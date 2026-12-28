class Solution {
    List<String> ans;
    public List<String> wordBreak(String s, List<String> wordDict) {
        ans = new ArrayList<>();
        HashSet<String> dict = new HashSet<>();
        for(int i = 0;i<wordDict.size();i++){
            dict.add(wordDict.get(i));
        }
        recur(0,s,"","",dict);
        return ans;
    }

    public void recur(int ind,String str,String sub,String main,HashSet<String> dict){
        if(ind >= str.length()){
            if(sub.length() == 0){
                ans.add(main);
            }
            return ;
        }

        char ch = str.charAt(ind);
        sub += ch;
        if(dict.contains(sub)){
            if(main.length() == 0){
                recur(ind+1,str,"",sub,dict);
            }
            else{
                recur(ind+1,str,"",main+" "+sub,dict);
            }
        }
        recur(ind+1,str,sub,main,dict);
    }
}