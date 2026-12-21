class Solution {
    public String[] findRelativeRanks(int[] score) {
        HashMap<Integer,Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
        int n = score.length;
        for(int i = 0;i<n;i++){
            map.put(score[i],i);
            pq.add(score[i]);
        }
        String[] ans = new String[n];
        for(int i = 0;i<n;i++){
            int val = pq.poll();
            String word = "";
            if(i == 0){
                word = "Gold Medal";
            }
            else if(i == 1){
                word = "Silver Medal";
            }
            else if(i == 2){
                word = "Bronze Medal";
            }
            else{
                word += (i+1);
            }
            ans[map.get(val)] = word;
        }
        return ans;
    }
}