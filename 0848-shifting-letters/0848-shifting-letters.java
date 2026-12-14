class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();
        int count = 0;
        int[] suff = new int[n];
        
        for(int i = n-1; i>=0; i--) {
            count += (shifts[i] % 26);
            suff[i] = count;
        }

        StringBuilder str = new StringBuilder();

        for(int i=0;i<n;i++){
            int idx = ((s.charAt(i) - 'a') + suff[i]) % 26;
            char shift = (char) ('a' + idx);
            str.append(shift);
        }

        return str.toString();
    }
}