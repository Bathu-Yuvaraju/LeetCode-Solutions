class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int windowLeft = 0;
		int windowSum = 0;
		int maxSum = Integer.MIN_VALUE;

        if(nums.length == 1)
        {
            return nums[0];
        }
		
		
		for(int windowRight = 0; 
				windowRight < nums.length;
				windowRight++)
		{
			windowSum = windowSum + nums[windowRight];
			if( windowRight - windowLeft + 1 >= k)
			{
                maxSum = Math.max(maxSum, windowSum);
				windowSum = windowSum - nums[windowLeft];
				
				
				
				windowLeft++;
			
			}			
		}
		
		return (double)maxSum / k;

      

    }
}