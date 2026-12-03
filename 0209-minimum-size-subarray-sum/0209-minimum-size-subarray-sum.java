class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i = 0, j=0, minSum = Integer.MAX_VALUE, currWin = 0;
        
        while (j<nums.length) {
            currWin += nums[j];

            while (currWin >= target) {
                minSum = Math.min(minSum, j - i + 1);
                currWin -= nums[i++];
            }

            j++;
        }
        return minSum == Integer.MAX_VALUE ? 0 : minSum;
    }
}