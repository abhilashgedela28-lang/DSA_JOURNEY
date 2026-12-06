class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        HashMap<Character,Integer> pmap=new HashMap<>();
        HashMap<Character,Integer> smap=new HashMap<>();
        int k = p.length();
        List<Integer> ans = new ArrayList<>();

        if(p.length() > s.length()){
            return ans;
        }

        for(int i = 0;i<k;i++){
            pmap.put(p.charAt(i),pmap.getOrDefault(p.charAt(i),0)+1);
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);   
        }
        if(smap.equals(pmap)){
            ans.add(0);
        }

        for(int i = k;i<s.length();i++){
            char ch = s.charAt(i);
            char last = s.charAt(i-k);
            smap.put(ch,smap.getOrDefault(ch,0)+1);
            if(smap.get(last) == 1){
                smap.remove(last);
            }
            else{
                smap.put(last,smap.get(last)-1);
            }
            if(smap.equals(pmap)){
                ans.add(i-k+1);
            }
        }
        return ans;
    }
}