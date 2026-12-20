class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Integer> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        boolean []arr = new boolean[s.length()];

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '(') st.push(i);
            else if(s.charAt(i) == ')'){
                if(st.isEmpty()) arr[i] = true ;
                else{
                    st.pop();
                }
            }
        }
        while (!st.isEmpty()){
            arr[st.pop()] = true;
        }
        for(int i =0 ; i<s.length(); i++){
            if(arr[i] == false){
                ans.append(s.charAt(i));
            }
        }

        return ans.toString();
        
    }
}