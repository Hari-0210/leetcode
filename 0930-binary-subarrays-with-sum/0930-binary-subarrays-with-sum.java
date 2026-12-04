class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private int atMost(int[] nums, int target) {
        if (target < 0) {
            return 0;
        }

        int left = 0;
        int count = 0;
        int currSum = 0;

        for (int right = 0; right < nums.length; right++) {
            currSum += nums[right];

            while (currSum > target) {
                currSum -= nums[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}