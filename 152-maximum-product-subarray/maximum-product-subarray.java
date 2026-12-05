class Solution {
    public int maxProduct(int[] nums) {
        int n=nums.length;
        int bestMaxTillNow=nums[0];
        int bestMinTillNow=nums[0];
        int maxProduct=nums[0];
        for(int i=1;i<n;i++){
            int currVal=nums[i];
            int maxProductTillNow=bestMaxTillNow*nums[i];
            int minProductTillNow=bestMinTillNow*nums[i];

            bestMaxTillNow=Math.max(currVal,Math.max(maxProductTillNow,minProductTillNow));
            bestMinTillNow=Math.min(currVal,Math.min(maxProductTillNow,minProductTillNow));

            maxProduct=Math.max(maxProduct,Math.max(bestMaxTillNow,bestMinTillNow));
        }
        return maxProduct;
    }
}