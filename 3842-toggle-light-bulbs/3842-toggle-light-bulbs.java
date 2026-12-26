class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        List<Integer> ans = new ArrayList<>();

        for (int ele : bulbs) freq[ele]++;

        for (int i=1;i<freq.length;i++){
            if (freq[i] % 2 == 1) ans.add(i);
        }

        return ans;

    }
}