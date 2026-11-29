class Solution {
    public int maxProduct(int[] nums) {
         int minCurr = nums[0];
        int maxCurr = nums[0];
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            if (num < 0) {
                int temp = minCurr;
                minCurr = maxCurr;
                maxCurr = temp;
            }
            minCurr = Math.min(minCurr * num,  num);
            maxCurr = Math.max(maxCurr * num,  num);
            max = Math.max(maxCurr, max);
        }
        return max;
    }
}