class Solution {
    public int minOperations(String[] logs) 
    {
        Stack<String> st = new Stack<>();
        

        for(String folder : logs)
        {
            if(folder.equals("../"))
            {
                if(!st.isEmpty())
                {
                    st.pop();
                }
            }
            else
            {
                if(!folder.equals("./"))
                {
                    st.push(folder);   
                }
            }
        }
        return st.size();
    }
}