import java.util.*;

class Solution {
    public String[] findWords(String[] words) 
    {
        HashSet<Character> hs1 = new HashSet<>();
        HashSet<Character> hs2 = new HashSet<>();
        HashSet<Character> hs3 = new HashSet<>();

        String firstRow = "qwertyuiop";
        String secondRow = "asdfghjkl";
        String thirdRow = "zxcvbnm";

        for(int i = 0; i < firstRow.length(); i++)
        {
            hs1.add(firstRow.charAt(i));
        }

        for(int j = 0; j < secondRow.length(); j++)
        {
            hs2.add(secondRow.charAt(j));
        }

        for(int k = 0; k < thirdRow.length(); k++)
        {
            hs3.add(thirdRow.charAt(k));
        }

        ArrayList<String> result = new ArrayList<>();

        for(int i = 0; i < words.length; i++)
        {
            String str1 = words[i].toLowerCase();
            boolean row1 = true, row2 = true, row3 = true;

            for(char ch : str1.toCharArray())
            {
                if(!hs1.contains(ch))
                    row1 = false;

                if(!hs2.contains(ch))
                    row2 = false;

                if(!hs3.contains(ch))
                    row3 = false;
            }

            if(row1 || row2 || row3)
            {
                result.add(words[i]);
            }
        }

        return result.toArray(new String[0]);
    }
}