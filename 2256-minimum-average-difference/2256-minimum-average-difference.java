class Solution {
   
    public int minimumAverageDifference(int[] nums) {
   
        int n = nums.length;
   
        int ans = 0;
   
        long minDiff = Long.MAX_VALUE;
        
        long totalSum = 0;

        for (int num : nums) {

            totalSum += num;
        }
        
        long prefixSum = 0;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            long suffixSum = totalSum - prefixSum;
            
            long prefixAvg = prefixSum / (i + 1);
            long suffixAvg = (i == n - 1) ? 0 : suffixSum / (n - 1 - i);
            
            long diff = Math.abs(prefixAvg - suffixAvg);
            
            if (diff < minDiff) {
 
                minDiff = diff;
 
                ans = i;
            }
        }
        
        return ans;
    }
}