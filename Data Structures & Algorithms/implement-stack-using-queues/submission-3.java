class MyStack {

    Queue<Integer> queue;
    public MyStack() {
        queue = new LinkedList<>();
    }
    
    public void push(int x) {
        queue.add(x);   
    }
    
    public int pop() {
        this.push(10); // special number
        int prev=queue.poll();
        while(!queue.isEmpty()){
            int cur = queue.poll();
            if(cur==10){
                return prev;
            }else {
                queue.add(prev);
                prev = cur;
            }
        }
        return prev;
    }
    
    public int top() {
        int result = this.pop();
        this.push(result);
        return result;
    }
    
    public boolean empty() {
        return queue.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */