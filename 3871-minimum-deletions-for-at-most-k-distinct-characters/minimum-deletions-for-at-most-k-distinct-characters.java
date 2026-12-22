
class Solution {
    public int minDeletion(String s, int k) 
    {
        int ans = 0;
        HashMap<Character,Integer> map = new HashMap<>();

        for(char ch : s.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        while(map.size() > k)
        {
            int minCount = Integer.MAX_VALUE;
            char minChar = ' ';

            for(Map.Entry<Character,Integer> e : map.entrySet())
            {
                if(e.getValue() < minCount)
                {
                    minCount = e.getValue();
                    minChar = e.getKey();
                }
            }
            ans += minCount;
            map.remove(minChar);
        }
        return ans;
    }
}
