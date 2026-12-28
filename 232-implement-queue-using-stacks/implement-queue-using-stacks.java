class MyQueue {

    Stack<Integer> st = new Stack<>();
    Stack<Integer> hlp = new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int x) {
         while(!st.isEmpty()){
            hlp.push(st.pop());
        }
        st.push(x);
        while(!hlp.isEmpty()){
            st.push(hlp.pop());
        }
    }
    
    public int pop() {
        // while(st.size()>1){
        //     hlp.push(st.pop());
        // }
        // int xx = st.pop();
        // while(!hlp.isEmpty()){
        //     st.push(hlp.pop());
        // }
        // return xx;
        return st.pop();
    }
    
    public int peek() {
        //  while(st.size()>1){
        //     hlp.push(st.pop());
        // }
        // int xx = st.peek();
        // while(!hlp.isEmpty()){
        //     st.push(hlp.pop());
        // }
        // return xx;
        return st.peek();
        
    }
    
    public boolean empty() {
        return (st.isEmpty()) ;
        
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */