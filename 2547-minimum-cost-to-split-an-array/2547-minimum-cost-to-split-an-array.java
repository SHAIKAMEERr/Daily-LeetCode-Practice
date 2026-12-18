import java.util.Arrays;

class Solution {
   
    public int minCost(int[] nums, int k) {
   
        int n = nums.length;

        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE);

        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {

            int[] count = new int[n];

            int trimmedLength = 0;

            for (int j = i; j < n; j++) {
              
                int freq = ++count[nums[j]];
                
                if (freq == 2) trimmedLength += 2; 
                    
                else if (freq > 2) trimmedLength += 1;

                long currentCost = (long) k + trimmedLength + dp[j + 1];
               
                if (currentCost < dp[i]) dp[i] = currentCost;
            }
        }

        return (int) dp[0];
    }
}
