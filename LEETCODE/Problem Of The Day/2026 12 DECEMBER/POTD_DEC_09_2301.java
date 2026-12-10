class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> map = new HashMap<>();

        for(int k = 0;k<mappings.length;k++){
            HashSet<Character> set = new HashSet<>();
            if(map.containsKey(mappings[k][0])){
                set = map.get(mappings[k][0]);
                set.add(mappings[k][1]);
                map.put(mappings[k][0],set);
            } 
            else{
                set.add(mappings[k][1]);
                map.put(mappings[k][0],set);
            }
        }
        System.out.println(map);
        int n = s.length();
        int m = sub.length();
        boolean flag = true;
        for(int k = 0;k+m<=n;k++){
            flag = true;
            for(int j = 0;j<m;j++){
                char ch = s.charAt(j+k);
                char ch2 = sub.charAt(j);
                if(ch == ch2){
                    continue;
                }
                else if(map.containsKey(ch2)){
                    HashSet<Character> set = map.get(ch2);
                    if(set.contains(ch)){
                        continue;
                    }
                    flag = false;
                    break;
                }
                else{
                    flag = false;
                    break;
                }
            }
            if(flag == true){
                return true;
            }
        }
        
        return false;
    }
}