class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) 
    {
        HashMap<Integer,List<Integer>> map = new HashMap<>();

        for(int i = 0; i < groupSizes.length; i++)
        {
            int size = groupSizes[i];

            if(!map.containsKey(size))
            {
                map.put(size,new ArrayList<>());
            }

            map.get(size).add(i);
        }
        List<List<Integer>> ans = new ArrayList<>();

        for(int key : map.keySet())
        {
            List<Integer> people = map.get(key);

            for(int i = 0; i < people.size(); i += key)
            {
                List<Integer> group = new ArrayList<>();

                for(int j = i; j < i + key; j++)
                {
                    group.add(people.get(j));
                }

                ans.add(group);
            }
        }
        return ans;
    }
}