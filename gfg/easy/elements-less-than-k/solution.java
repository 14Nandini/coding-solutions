import java.util.*;

class Solution {
    public ArrayList<Integer> elementsLessThanK(int[] arr, int k) {
        // code here
        ArrayList<Integer> res = new ArrayList<Integer>();
        for(int a : arr){
            if(a < k) res.add(a);
        }
        return res;
    }
}