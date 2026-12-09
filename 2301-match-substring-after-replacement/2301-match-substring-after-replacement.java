class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (char[] row : mappings) {
            map.computeIfAbsent(row[0], k -> new HashSet<>()).add(row[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && 
                    (!map.containsKey(a) || !map.get(a).contains(b))) {
                    break;
                }
                j++;
            }

            if (j == m) return true;
        }

        return false;
    }
}