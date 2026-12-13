class Solution {
    public String replaceDigits(String s) 
    {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0; i < sb.length(); i++)
        {
            if(Character.isDigit(sb.charAt(i)))
            {
                char ch = sb.charAt(i - 1);
                int digit = sb.charAt(i) - '0';

                sb.setCharAt(i, (char)(ch + digit));
            }
        }
        return sb.toString();
    }
}