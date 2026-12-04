class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) {
            return 0;
        }
         int left = 0, right = 0, count = 0, currProduct = 1;
        for (right = 0; right < nums.length; right++) {
            currProduct = currProduct * nums[right];
            IO.println("currProduct " + currProduct);
            while (currProduct >= k) {
                currProduct = currProduct / nums[left];
                IO.println("currProduct1 " + currProduct);
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}