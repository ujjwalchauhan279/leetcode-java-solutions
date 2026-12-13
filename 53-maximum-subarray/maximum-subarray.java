class Solution {
    public int maxSubArray(int[] nums) {
        int r = 0;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;

        while(r<nums.length){
            sum+=nums[r];
            maxSum = Math.max(maxSum, sum);
            if(sum<0) sum = 0;
            r++;
        }

        return maxSum;

    }
}