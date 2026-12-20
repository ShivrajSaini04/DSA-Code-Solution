class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long maxSum = 0;
        long minSum = 0;

        Stack<Integer> st = new Stack<>();

        // Sum of subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                  (i == n || nums[st.peek()] < nums[i])) {

                int idx = st.pop();

                int left = st.isEmpty() ? idx + 1 : idx - st.peek();
                int right = i - idx;

                maxSum += (long) nums[idx] * left * right;
            }

            st.push(i);
        }

        st.clear();

        // Sum of subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                  (i == n || nums[st.peek()] > nums[i])) {

                int idx = st.pop();

                int left = st.isEmpty() ? idx + 1 : idx - st.peek();
                int right = i - idx;

                minSum += (long) nums[idx] * left * right;
            }

            st.push(i);
        }

        return maxSum - minSum;
    }
}