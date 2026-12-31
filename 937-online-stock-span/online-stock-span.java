class StockSpanner {
    Stack<int[]> st = null ;
    public StockSpanner() {
        st = new Stack<>();
    }
    
    public int next(int price) {
        // pehle st.peek()[0] pr price rkhenge agr new price se chota huaa toh remove krenge 
        int count = 1;
            while(!st.isEmpty() && price >= st.peek()[0]){
                // st.pop();
               count += st.pop()[1];
            }
                st.push(new int[]{price, count});
        return st.peek()[1] ;
    }
}