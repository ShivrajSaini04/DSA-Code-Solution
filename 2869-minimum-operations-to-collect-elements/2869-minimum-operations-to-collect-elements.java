class Solution {
    public int minOperations(List<Integer> nums, int k) {
        HashSet<Integer> set = new HashSet<>();
         int i=0;
        for ( i=nums.size() - 1; i >=0 ;i--){
            if (set.size() == k) break;
            if (nums.get(i) <= k ) set.add(nums.get(i));
        }
        return nums.size() - i -1;
    }
}