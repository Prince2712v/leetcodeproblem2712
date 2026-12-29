class Solution {
    public int countStudents(int[] st, int[] sand) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<st.length; i++){
            q.add(st[i]);
        }
        int count =0;
        int n = q.size();
        for(int i=0;i<n;){
            if(q.peek() == sand[i]){ q.remove() ;
             i++; count =0; }
            else{
                if(count == n) return q.size();
                q.add(q.remove());
                count++;
            }
        } 
        return q.size();
        
    }
}