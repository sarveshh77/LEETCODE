class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        List<Integer> al = new ArrayList<>();
        for(int i = 0; i < bulbs.size(); i++)
        {
            if(al.contains(bulbs.get(i)))
            {
                al.remove(al.remove(Integer.valueOf(bulbs.get(i))));
            }
            else
            {
                al.add(bulbs.get(i));
            }
        }
        Collections.sort(al);
        return al;
    }
}