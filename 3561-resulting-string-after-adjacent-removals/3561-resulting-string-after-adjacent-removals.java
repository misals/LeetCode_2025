class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            char currCh = s.charAt(i);

            if (!st.isEmpty()) {
                char ch = st.peek();

                if (currCh == ch - 1 || currCh == ch + 1) {
                    st.pop();
                    continue;
                } else if ((currCh == 'a' && ch == 'z') || (currCh == 'z' && ch == 'a')) {
                    st.pop();
                    continue;
                }
            }
            st.push(currCh);
        }

        StringBuilder sb = new StringBuilder();

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}