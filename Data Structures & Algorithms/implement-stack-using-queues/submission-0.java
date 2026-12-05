class MyStack {

    Queue<Integer> queue;
    public MyStack() {
        queue = new LinkedList<>();
    }
    
    public void push(int x) {
        queue.add(x);   
    }
    
    public int pop() {
        Queue<Integer> queue1 = new LinkedList<>();
        int result=0;
        while(!queue.isEmpty()){
            result = queue.poll();
            if(!queue.isEmpty())
                queue1.add(result);
        }
        queue = queue1;
        return result;
    }
    
    public int top() {
        Queue<Integer> queue1 = new LinkedList<>();
        int result=-1 ;
        while(!queue.isEmpty()){
            result = queue.poll();
            queue1.add(result);
        }
        queue = queue1;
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