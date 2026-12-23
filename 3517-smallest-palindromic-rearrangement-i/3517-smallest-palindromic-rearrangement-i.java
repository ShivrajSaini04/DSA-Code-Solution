class Solution {
    public String smallestPalindrome(String s) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder str = new StringBuilder();
        char mid = '\0';

        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);

            for (int j = 0; j < freq[i] / 2; j++) {
                str.append(ch);
            }

            if (freq[i] % 2 == 1) {
                mid = ch;
            }
        }

        StringBuilder ans = new StringBuilder(str);

        if (mid != '\0') ans.append(mid);

        ans.append(str.reverse());

        return ans.toString();
    }
}