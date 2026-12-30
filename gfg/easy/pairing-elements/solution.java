class Solution {
    public ArrayList<ArrayList<Integer>> arrayOfPairs(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        int l = 0, r = arr.length-1;
        while(l <= r){
            ArrayList<Integer> al = new ArrayList<>();
            al.add(arr[l]);
            al.add(arr[r]);
            res.add(al);
            l++;
            r--;
        }
        return res;
    }
}