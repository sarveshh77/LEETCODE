class Solution {
    public String capitalizeTitle(String title) {
        String[] arr = title.split(" ");

        for(int i = 0; i < arr.length; i++) {
            String str = arr[i].toLowerCase();

            if(str.length() < 3) {
                arr[i] = str;
            }
            else {
                arr[i] = Character.toUpperCase(str.charAt(0)) + str.substring(1);
            }
        }

        return String.join(" ", arr);
    }
}