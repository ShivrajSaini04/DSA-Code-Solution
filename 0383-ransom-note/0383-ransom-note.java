class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int n = magazine.length();
        int[] freq = new int[26];

        for (int i=0;i<n;i++){
            freq[magazine.charAt(i) - 'a']++;
        }

        for (int i=0;i<ransomNote.length();i++){
            if (freq[ransomNote.charAt(i) - 'a'] == 0) return false;
            freq[ransomNote.charAt(i) - 'a']--;
        }

        return true;
    }
}