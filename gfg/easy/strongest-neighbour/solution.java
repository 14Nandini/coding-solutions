class Solution {
    public ArrayList<Integer> maxAdj(int[] arr) {
        // code here
        ArrayList<Integer> res = new ArrayList<Integer>();
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] > arr[i+1]) res.add(arr[i]);
            else res.add(arr[i+1]);
        }
        return res;
    }
};