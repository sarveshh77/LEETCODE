import java.util.*;

class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String s : cpdomains) {

            String[] parts = s.split(" ");

            int count = Integer.parseInt(parts[0]);
            String domain = parts[1];

            map.put(domain, map.getOrDefault(domain, 0) + count);

            for (int i = 0; i < domain.length(); i++) {

                if (domain.charAt(i) == '.') {

                    String subdomain = domain.substring(i + 1);

                    map.put(subdomain, map.getOrDefault(subdomain, 0) + count);
                }
            }
        }

        List<String> result = new ArrayList<>();

        for (String key : map.keySet()) {
            result.add(map.get(key) + " " + key);
        }

        return result;
    }
}