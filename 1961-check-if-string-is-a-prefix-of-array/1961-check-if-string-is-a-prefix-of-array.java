class Solution {
    public boolean isPrefixString(String s, String[] words) {

        if (s.charAt(0) != words[0].charAt(0)) return false;
        StringBuilder str = new StringBuilder();

        for (String pre : words){
            str.append(pre);

            if (str.length() >= s.length()) break;
        }

        if (s.equals(str.toString())) return true;

        return false;
        
    }
}