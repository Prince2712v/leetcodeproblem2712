class Solution {
    public int[] nextGreaterElement(int[] arr, int[] brr) {
        Stack<Integer> st = new Stack<>();
        int n = brr.length;
        int [] ans = new int[n];
        for(int i=n-1;i>-1;i--){
            
            while(!st.isEmpty() && st.peek()<brr[i]){
                st.pop();

            }
            if(st.isEmpty()){
                ans[i] = -1;
            }
            else{
                ans[i] = st.peek();
                
            }
            st.push(brr[i]);
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0;j<brr.length; j++){
                if(arr[i] == brr[j]){
                    arr[i] = ans[j];
                    break;
                }
            }
        }
        return arr ;
    }
}