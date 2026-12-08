import java.util.*;

class Solution {
   
    public boolean splitArraySameAverage(int[] nums) {
   
        int n = nums.length;
   
        if (n == 1) return false;

        int totalSum = 0;
       
        for (int num : nums) totalSum += num;

        for (int i = 0; i < n; i++) nums[i] = nums[i] * n - totalSum;

        int mid = n / 2;
        
        Set<Integer> leftSums = new HashSet<>();

        for (int mask = 1; mask < (1 << mid); mask++) {
           
            int sum = 0;
           
            for (int i = 0; i < mid; i++) {
           
                if ((mask & (1 << i)) != 0) sum += nums[i];
            }
            
            if (sum == 0) return true;

            leftSums.add(sum);
        }

        int rightLen = n - mid;

        for (int mask = 1; mask < (1 << rightLen); mask++) {

            int sum = 0;

            for (int i = 0; i < rightLen; i++) {

                if ((mask & (1 << i)) != 0) sum += nums[mid + i];
            
            }
            
            if (sum == 0 || (mask != (1 << rightLen) - 1 && leftSums.contains(-sum))) return true;
        }

        return false;
    }
}