class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        // Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i=0; i<n;i++){
            if(st.size()>0 && s.charAt(i) == st.peek()){
                st.pop();

            }
            else st.push(s.charAt(i));
        }
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()) {
    ans.append(st.pop());
}

        ans.reverse();
       return ans.toString(); 
    }
}