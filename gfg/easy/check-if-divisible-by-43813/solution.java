class Solution {
    boolean divisibleBy4(String s) {
        // code here
        int n = s.length();
        if(n == 1)
            return (s.charAt(0)-'0')%4 == 0;
        String last = s.substring(n-2);
        return Integer.parseInt(last) % 4 == 0;
    }
}