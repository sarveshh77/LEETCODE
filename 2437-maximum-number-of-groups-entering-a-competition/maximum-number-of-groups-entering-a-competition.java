class Solution {
    public int maximumGroups(int[] grades) 
    {
        int groups = 0;
        int students = 0;

        int n = grades.length;

        while(students + groups + 1<= n)
        {
           groups++;
           students+= groups;
        }

        return groups;
    }
}