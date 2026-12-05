class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n=nums.length;
        int bestMaxTillNow=nums[0];
        int bestMinTillNow=nums[0];

        int maxSum=nums[0];
        int minSum=nums[0];

        for(int i=1;i<n;i++){
            int maxCurrVal=nums[i];
            int maxValIncluded=bestMaxTillNow+nums[i];

            bestMaxTillNow=Math.max(maxValIncluded,maxCurrVal);
            maxSum=Math.max(maxSum,bestMaxTillNow);

            int minCurrVal=nums[i];
            int minValIncluded=bestMinTillNow+nums[i];

            bestMinTillNow=Math.min(minValIncluded,minCurrVal);
            minSum=Math.min(minSum,bestMinTillNow);
        }
        return Math.max(Math.abs(maxSum),Math.abs(minSum));
    }
}