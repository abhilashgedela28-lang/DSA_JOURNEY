class MedianFinder {
    PriorityQueue<Integer> min;
    PriorityQueue<Integer> max;
    int size ;
    public MedianFinder() {
        min = new PriorityQueue<>((a,b) -> Integer.compare(a,b));
        max = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
        size = 0;
    }
    
    public void addNum(int num) {
        size++;
        if(size%2 == 1){
            max.add(num);
        }
        else{
            min.add(num);
        }
        if(min.size() > 0 && max.size() >0 && max.peek() > min.peek()){
            max.add(min.poll());
            min.add(max.poll());
        }
    }
    
    public double findMedian() {
        if(size%2 == 1){
            return max.peek()*1.0;
        }
        return (max.peek()+min.peek())*1.0/2;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */