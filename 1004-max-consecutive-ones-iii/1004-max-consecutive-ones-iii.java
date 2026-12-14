class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, zerosCount = 0, count = 0, maxCount = 0;

        for (int right = 0; right < nums.length; right++) {
            int readEle = nums[right];
            if (readEle == 0) {
                zerosCount++;
            }
            while (zerosCount > k) {
                if (nums[left] == 0) {
                    zerosCount--;
                }
                left++;
            }
            count = right - left + 1;
            maxCount = Math.max(count, maxCount);
        }
        return maxCount;
    }
}
