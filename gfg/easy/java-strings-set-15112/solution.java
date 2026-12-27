class Solution {
    public String concatReverse(String s1, String s2) {
        // code here
        String str = s1.concat(s2);
        return new StringBuilder(str).reverse().toString();
    }
}