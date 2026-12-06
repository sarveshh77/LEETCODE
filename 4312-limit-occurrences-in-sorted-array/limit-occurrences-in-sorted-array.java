import java.util.*;

class Solution {
    public int[] limitOccurrences(int[] nums, int k) 
    {
        Hashtable<Integer,Integer> map = new Hashtable<>();
        ArrayList<Integer> al = new ArrayList<>();

        for(int num : nums)
        {
            int count = map.getOrDefault(num,0);
            if(count < k)
            {
                al.add(num);
                map.put(num,count + 1);
            }
        }
        int[] arr = new int[al.size()];

        for(int i = 0; i < al.size(); i++)
        {
            arr[i] = al.get(i);
        }
        return arr;

    }
}