class Solution {
    public int[] countOddEven(int[] arr) {
        // Code here
        int[] res = new int[2];
        int oCnt = 0, eCnt = 0;
        for(int a : arr){
            if(a % 2 == 0) eCnt++;
            else oCnt++;
        }
        res[0] = oCnt;
        res[1] = eCnt;
        return res;
    }
}