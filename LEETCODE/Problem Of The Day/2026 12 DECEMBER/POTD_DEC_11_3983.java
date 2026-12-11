class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int swap = 0;
        System.out.println(s.length()+" "+t.length());
        if(s.length() > t.length()){
            return false;
        }
        int index = 1;
        int swapIndex = -1;
        if(s.charAt(0) != t.charAt(0)){
            swap = 1;
            swapIndex = 0;
        }
        for(int i = 1;i<t.length();i++){
            if(index == s.length()){
                return true;
            }
            char sprev = s.charAt(index-1);
            char tcurr = t.charAt(i);
            char scurr = s.charAt(index);
            if(scurr != tcurr){
                if(sprev == tcurr && swap == 1 && swapIndex == index-1){
                    swap = 0;
                    swapIndex = -1;
                }
                else if(swap == 0){
                    swap = 1;
                    index++;
                    swapIndex = index-1;
                }
            }
            else{
                index++;
            }
        }
        if(index == s.length()){
            return true;
        }
        return false;
    }
}