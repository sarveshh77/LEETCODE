class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        HashMap<Character,Integer> hmap=new HashMap<>();

        for(char c:s.toCharArray()){
            hmap.put(c,hmap.getOrDefault(c,0)+1);
        }

        PriorityQueue<Character> pq=new PriorityQueue<>((a,b)->b-a);

        pq.addAll(hmap.keySet());
        StringBuilder sb=new StringBuilder();
        int rep=repeatLimit;
        
        while(pq.size()>0){
            char c=pq.poll();
        
            if(rep>0){
                    
                    int ct=hmap.get(c);

                    if(ct>0 && rep>0){
                        sb.append(c);
                        ct--;
                        rep--;

                    }

                    if(ct==0){
                        rep=repeatLimit;

                    }
                    hmap.put(c,ct);

                    if(hmap.get(c)>0){
                        pq.add(c);
                    }

    

            }else{
                   if(pq.isEmpty()){
                            return sb.toString();
                    }
                

              char c1 = pq.poll();

                rep=repeatLimit;
                int ct=hmap.get(c1);

                    if(ct>0 && rep>0){
                        sb.append(c1);
                        ct--;
                        rep--;

                    }

                    
                        rep=repeatLimit;

                    
                    hmap.put(c1,ct);

                    if(hmap.get(c1)>0){
                        pq.add(c1);
                    }

                    pq.add(c);

                    






            }
            


        }
        return sb.toString();
        
    }
}