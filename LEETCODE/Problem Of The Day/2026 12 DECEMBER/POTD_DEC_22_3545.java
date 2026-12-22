class Solution {
    class Pair{
        char x;
        int val;
        public Pair(char x,int val){
            this.x = x;
            this.val = val;
        }
    }
    public int minDeletion(String s, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.val,b.val));
        HashMap<Character,Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char x: map.keySet()){
            Pair p = new Pair(x,map.get(x));
            pq.add(p);
        }

        if(map.size() <=k){
            return 0;
        }
        int ans = 0;
        while(pq.size() > k){
            Pair p = pq.poll();
            ans += p.val;
        }
        return ans;

    }
}