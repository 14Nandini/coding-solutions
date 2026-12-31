class Solution {
    public int specialIntegers(int[] arr) {
        // code here
        HashSet<Integer> hs = new HashSet<>();
        for(int a : arr) hs.add(a);
        int count = 0;
        for(int a : hs){
            if(hs.contains(a+1) && hs.contains(a-1)) count++;
        }
        return count;
    }
}