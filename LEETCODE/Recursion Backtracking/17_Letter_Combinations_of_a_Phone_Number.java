class Solution {
    HashMap<Character,String> map;
    public Solution(){
        map = new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        func(digits.length()-1,"",digits,ans);
        return ans;
    }

    public void func(int ind,String st,String digits,List<String> list){
        if(ind < 0){
            list.add(st);
            return ;
        }
        String ans = map.get(digits.charAt(ind));
        for(int i = 0;i<ans.length();i++){
            char ch = ans.charAt(i);
            func(ind-1,ch+st,digits,list);
        }
    }
}