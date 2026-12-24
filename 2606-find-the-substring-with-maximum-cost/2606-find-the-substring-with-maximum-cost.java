class Solution {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();

        for (int i=0;i<chars.length();i++){
            map.put(chars.charAt(i) , vals[i]);
        }

        int max = 0 , curr = 0;

        for(int i=0; i<n; i++){
            if (map.containsKey(s.charAt(i))){
                curr += map.get(s.charAt(i));
            }else {
                curr += (s.charAt(i) - 'a' + 1);
            }

            max = Math.max(max,curr);

            if (curr < 0) curr = 0;
        }

        return max;
    }
}