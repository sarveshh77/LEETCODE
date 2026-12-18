class Solution {
    public String getSmallestString(int n, int k) {

        HashMap<Integer, Character> map = new HashMap<>();

        for (char ch = 'a'; ch <= 'z'; ch++) {
            map.put(ch - 'a' + 1, ch);
        }

        char[] arr = new char[n];

        for (int i = 0; i < n; i++) {
            arr[i] = 'a';
        }

        k = k - n;

        for (int i = n - 1; i >= 0; i--) {

            int add = Math.min(25, k);

            arr[i] = map.get(add + 1);

            k = k - add;
        }

        return new String(arr);
    }
}