class Solution {
    class Pair{
        int x;
        double y;
        public Pair(int x,double y){
            this.x = x;
            this.y = y;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Double.compare(a.y,b.y));

        for(int i = 0;i<points.length;i++){
            int x = points[i][0];
            int y = points[i][1];
            double val = Math.sqrt(x*x+y*y);
            Pair p = new Pair(i,val);
            pq.add(p);
        }
        int[][] ans = new int[k][2];
        int i = 0;
        while(k-->0){
            Pair p = pq.poll();
            int index = p.x;
            ans[i][0] = points[index][0];
            ans[i++][1] = points[index][1];
        }
        return ans;
    }
}