class Solution {
    public int secondHighest(String s) 
    {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for(char ch : s.toCharArray())
        {
            boolean flag =Character.isDigit(ch);
            if(flag)
            {
                if(ch-'0' > max1)
                {
                    max2 = max1;
                    max1 = ch-'0';
                }
                else if(ch-'0' > max2 && ch-'0'!=max1)
                {
                    max2 = ch-'0';
                }
            }
        }
        if(max2 == Integer.MIN_VALUE)
        {
            return -1;
        }
        return max2;
    }
}