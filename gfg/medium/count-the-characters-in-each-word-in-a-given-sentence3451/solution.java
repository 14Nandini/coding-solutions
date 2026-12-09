class Solution {
    ArrayList<Integer> wordLengths(String s) {
        // code here
        ArrayList<Integer>res = new ArrayList<>();
        int sum = 0;
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i)!=' ')
            {
                sum++;
            }
            else
            {
                res.add(sum);
                sum = 0;
            }
        }
        res.add(sum);
        return res;
    }
}
