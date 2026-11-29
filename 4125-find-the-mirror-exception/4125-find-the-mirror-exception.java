class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;

        for(int ele : nums) set.add(ele);

        for(int i =0;i<n;i++){
            int num = nums[i];
            int rev = 0;
            while(num != 0){
               rev = (rev * 10) + (num % 10);
               num /= 10;
            }
            if (!set.contains(rev)) return nums[i];
        }

        return -1;
    }
}