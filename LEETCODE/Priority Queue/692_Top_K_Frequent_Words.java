class Solution {
    class Pair{
        String val;
        int count;
        public Pair(String val,int count){
            this.val = val;
            this.count = count;
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String x: words){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> {
            if(x.count > y.count){
                return -1;
            }
            else if(x.count < y.count){
                return 1;
            }
            else{
                return x.val.compareTo(y.val);
            }
        });
        for(String x: map.keySet()){
            Pair pair = new Pair(x,map.get(x));
            pq.add(pair);
        } 
        ArrayList<String> ans = new ArrayList<>();
        for(int i = 0; i < k; i++){
            ans.add(pq.poll().val);
        }
        return ans;
    }
}