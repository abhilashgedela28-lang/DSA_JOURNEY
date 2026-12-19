class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String temp = "";

        for(String str : words){
            temp += str;
            if(temp.equals(s)){
                return true;
            }
        }
        return false;
    }
}