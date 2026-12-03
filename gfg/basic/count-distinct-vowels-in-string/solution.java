class Solution {
    public int countVowels(String s) {
        // code here
        HashMap<Character, Integer> hm = new HashMap<>();
        String vowels = "aeiou";
        for(char ch : s.toCharArray()){
            if(vowels.indexOf(ch) != -1){
                hm.put(ch, hm.getOrDefault(ch, 0) + 1);
            }
        }
        return hm.size();
    }
}