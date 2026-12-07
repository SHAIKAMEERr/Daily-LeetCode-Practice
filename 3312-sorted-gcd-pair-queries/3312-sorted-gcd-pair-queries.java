import java.util.Arrays;

class Solution {
  
    public int[] gcdValues(int[] nums, long[] queries) {
  
        int maxVal = 0;
  
        for (int num : nums) {
  
            maxVal = Math.max(maxVal, num);
        }

        int[] freq = new int[maxVal + 1];
      
        for (int num : nums) freq[num]++;

        long[] gcdCount = new long[maxVal + 1];

        for (int i = maxVal; i >= 1; i--) {

            long multiples = 0;

            for (int j = i; j <= maxVal; j += i) {

                multiples += freq[j];

                if (j > i) gcdCount[i] -= gcdCount[j];
            }

            gcdCount[i] += multiples * (multiples - 1) / 2;
        }

        for (int i = 1; i <= maxVal; i++) {

            gcdCount[i] += gcdCount[i - 1];
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            ans[i] = upperBound(gcdCount, queries[i]);
        }

        return ans;
    }

    private int upperBound(long[] prefixSum, long target) {

        int left = 1, right = prefixSum.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (prefixSum[mid] > target) right = mid;
          
            else left = mid + 1;
        }
    
        return left;
    }
}
