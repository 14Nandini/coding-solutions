class Solution {
    public boolean checkIdentical(int a[], int b[]) {
        // code here
        if(a.length != b.length) return false;
        for(int i = 0; i < a.length; i++){
            if(a[i] != b[i]) return false;
        }
        return true;
    }
}