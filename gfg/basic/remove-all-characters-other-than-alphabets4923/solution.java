class Solution {
    public String removeChars(String s) {
        // code here
        String res = s.replaceAll("[^a-zA-Z]", "");
        return res;
    }
};