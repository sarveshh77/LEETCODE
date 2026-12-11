class Solution {
    public String resultingString(String s)
    {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray())
        {
            if(!st.isEmpty())
            {
                if(Math.abs(st.peek() - ch) == 1 || Math.abs(st.peek() - ch) == 25)
                {
                    st.pop();
                }
                else
                {
                    st.push(ch);
                }
            }
            else
            {
                st.push(ch);
            }
           
        }
        while(!st.isEmpty())
        {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}