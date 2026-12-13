class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long count = 0;

        for(int i=0; i<n ;i++ ){
            int sum = 0;
            int num = nums[i];
            while( num != 0){
                sum += num % 10;
                num /= 10;
            }
            nums[i] = sum;
        }

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=d;i<n;i++){
            map.put(nums[i-d] , map.getOrDefault(nums[i-d] , 0) + 1);

            count +=  map.getOrDefault(nums[i] , 0);
        }
        return count;
    }
}