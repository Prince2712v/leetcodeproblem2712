class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        int count = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                st.push(s.charAt(i));
            }
            else if(s.charAt(i) == ')'){
                if(st.size()>0 && st.peek() == '(') st.pop();
                else if(st.size()==0) count++ ;
            }
        }
        count += st.size();

        return count ;
        
    }
}