class Solution {
    public int longestPalindrome(String[] words) {
        HashMap<String,Integer> map = new HashMap<>();
        int ans = 0;
        for(int i = 0;i<words.length;i++){
            map.put(words[i],map.getOrDefault(words[i],0)+1);
        }
        boolean flag = false;
        for(String str: map.keySet()){
            String temp = str.charAt(1)+""+str.charAt(0);
            if(map.containsKey(temp)){
                if(str.charAt(1) != str.charAt(0)){
                    ans += 2*Math.min(map.get(str),map.get(temp));
                }
                else{
                    if(str.charAt(1) == str.charAt(0)){
                        if(map.get(str)%2 == 1){
                            flag = true;
                            ans += 2*(map.get(str)-1);
                        }
                        else{
                            ans += 2*(map.get(str));
                        }
                    }
                }
            }
        }
        if(flag == true){
            ans+= 2;
        }
        
        return ans;
    }
}