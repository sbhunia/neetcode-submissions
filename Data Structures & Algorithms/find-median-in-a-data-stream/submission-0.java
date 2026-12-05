class MedianFinder {

    PriorityQueue<Integer> minHeap, maxHeap;
    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap= new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        if(maxHeap.isEmpty())
            maxHeap.offer(num);
        else if(num>maxHeap.peek())
            minHeap.offer(num);
        else
            maxHeap.offer(num);

        if(minHeap.size()>maxHeap.size()+1)
            maxHeap.offer(minHeap.poll());
        else if(maxHeap.size()>minHeap.size()+1)
            minHeap.offer(maxHeap.poll());
    }
    
    public double findMedian() {
        if(minHeap.size()==maxHeap.size())
            return (double) 0.5* (minHeap.peek()+maxHeap.peek());
        if(minHeap.size()>maxHeap.size())
            return minHeap.peek();
        else
            return maxHeap.peek();

    }
}
