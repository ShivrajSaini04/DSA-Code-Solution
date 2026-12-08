class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int ele : nums) total += ele;

        long prefix = 0;
        long min = Integer.MAX_VALUE;
        int idx = 0;

        for (int i=0;i<n;i++){
            prefix += nums[i];
            long fir =  (prefix / (i+1));
            long sec = (n-i-1 == 0) ? 0 :  (total - prefix) / (n-1 -i);
            long average = Math.abs( fir - sec);

            if (average < min ) {
                idx = i;
                min = average;
            }
        }
        return idx;
    }
}