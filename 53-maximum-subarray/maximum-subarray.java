class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int bestSumTillNow=nums[0];
        int maxSum=nums[0];
        for(int i=1;i<n;i++){
            int valIncluded=bestSumTillNow+nums[i];
            int currVal=nums[i];
            bestSumTillNow=Math.max(valIncluded,currVal);
            maxSum=Math.max(maxSum,bestSumTillNow);
        }
        return maxSum;
    }
}