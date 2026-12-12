class Solution {
    public long maxProduct(int[] nums) {

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(b,a));

        for(int i = 0;i < nums.length;i++){
            pq.add(Math.abs(nums[i]));
        }

        long val = 100000;
        val *= pq.poll();
        
        return val * pq.poll();
    }
}