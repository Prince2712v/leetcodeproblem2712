class StockSpanner {
    Stack<int[]> st = null ;
    public StockSpanner() {
        st = new Stack<>();
    }
    
    public int next(int price) {
        // pehle st.peek()[0] pr price rkhenge agr new price se chota huaa toh remove krenge 
        int count = 1;
        if(st.isEmpty()){

             st.push(new int[]{price, count});
             return count;
        }
        else{
            while(!st.isEmpty() && price >= st.peek()[0]){
                // st.pop();
               count += st.pop()[1];
            //    count++;
            }
            // if(price<= st.peek()[0] ){
                st.push(new int[]{price, count});

                
            // }
            

        }
        return st.peek()[1] ;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */