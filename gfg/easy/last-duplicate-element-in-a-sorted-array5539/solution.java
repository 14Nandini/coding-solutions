class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        int[] res = new int[2];
        res[0] = -1;
        res[1] = -1;
        ArrayList<Integer> al = new ArrayList<>();
        for(int i = arr.length - 1; i >= 0; i--){
            if(al.contains(arr[i])){
                res[0] = i+1;
                res[1] = arr[i];
                break;
            }
            else{
                al.add(arr[i]);
            }
        }
        return res;
    }
}
