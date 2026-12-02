class Solution {
    public int[] countArray(int[] arr, int x) {
        // code here
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int a : arr){
            hm.put(a,hm.getOrDefault(a, 0) + 1);
        }
        int n = arr.length;
        int[] res = new int[n];
        for(int i = 0; i < n; i++){
            int t = (int)(Math.floor((arr[i] + x) / 2));
            if(hm.containsKey(t)) res[i] = hm.get(t);
            else res[i] = 0;
        }
        return res;
        
    }
}
