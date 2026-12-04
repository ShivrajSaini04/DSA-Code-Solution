class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i=0;i<n/2;i++){
           if (s.charAt(i) == s.charAt(n-i-1)) return i;
        }
        return (n % 2 == 0) ? -1 : n/2;
    }
}