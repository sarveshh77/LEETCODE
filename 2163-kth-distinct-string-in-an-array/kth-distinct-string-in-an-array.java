class Solution {
    public String kthDistinct(String[] arr, int k) 
    {
        HashMap<String,Integer> map = new HashMap<>();
       

        for(String s : arr)
        {
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String a : arr)
        {
            if(map.get(a) == 1)
            {
                k--;
            }
            if(k == 0)
            {
                return a;
            }
        }
        return "";
    }
}