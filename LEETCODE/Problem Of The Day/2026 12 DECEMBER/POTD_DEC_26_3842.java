class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();

        for(int i = 0;i<bulbs.size();i++){
            int ele = bulbs.get(i);
            if(ans.indexOf(ele) == -1){
                ans.add(ele);
            }
            else{
                ans.remove(ans.indexOf(ele));
            }
        }
        Collections.sort(ans);
        return ans;
    }
}