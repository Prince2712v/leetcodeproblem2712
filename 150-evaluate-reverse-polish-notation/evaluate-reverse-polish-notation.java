class Solution {
    public int evalRPN(String[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        // Integer.parseInt(arr[i]);
        for (int i = 0; i < n; i++) {
            if (arr[i].equals("+")) {
                int a = st.pop();
                int b = st.pop();
                st.push(a + b);
                // Addition
            } else if (arr[i].equals("-")) {
                int b = st.pop();
                int a = st.pop();

                st.push(a - b);
            } else if (arr[i].equals("*")) {
                int a = st.pop();
                int b = st.pop();
                st.push(a * b);

            } else if (arr[i].equals("/")) {
                int b = st.pop();
                int a = st.pop(); 

                st.push(a / b);
            } else {
                int x = Integer.parseInt(arr[i]);
                st.push(x);
            }

        }
        int xx = st.pop();
        return xx;

    }
}