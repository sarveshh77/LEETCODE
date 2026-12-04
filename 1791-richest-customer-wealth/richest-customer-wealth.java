class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        ArrayList<Integer> al = new ArrayList<>();
        int sum = 0;

        for(int i = 0; i < accounts.length; i++)
        {
            for(int j = 0; j < accounts[0].length; j++)
            {
                sum+= accounts[i][j];
            }
            al.add(sum);
            sum = 0;
        }
        return Collections.max(al);
    }
}