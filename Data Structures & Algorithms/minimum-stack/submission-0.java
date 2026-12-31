class MinStack {
    Deque<Integer> minStack;
    Deque<Integer> outStack;

    public MinStack() {
        minStack = new ArrayDeque<>();
        outStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        minStack.push(val);
        if(outStack.isEmpty() || val <= outStack.peek()) {
            outStack.push(val);
        }
    }
    
    public void pop() {
        int removed = minStack.pop();
        if(removed == outStack.peek()) {
            outStack.pop();
        }
    }
    
    public int top() {
        return minStack.peek();
    }
    
    public int getMin() {
        return outStack.peek();
    }
}
