class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long cur=0;
        long total=0;

        for(int i=1; i<=s.length(); i++){
            int c = s.charAt(i-1) - 'a';
            cur += i - last[c];
            total += cur;
            last[c] = i;
        }
        return total;
    }
}