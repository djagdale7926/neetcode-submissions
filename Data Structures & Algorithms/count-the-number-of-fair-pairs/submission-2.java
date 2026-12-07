class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {

        Arrays.sort(nums);

        return count(nums, upper) - count(nums, lower - 1);
    }

    public long count(int[] nums, int target) {

        int s = 0;
        int e = nums.length - 1;

        long count = 0;

        while (s < e) {

            long sum = (long) nums[s] + nums[e];

            if (sum <= target) {

                count += e - s;
                s++;

            } else {
                e--;
            }
        }

        return count;
    }
}
