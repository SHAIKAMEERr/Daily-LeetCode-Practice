import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
   
    public int largestInteger(int num) {
   
        // Max-heaps for odd and even digits
        PriorityQueue<Integer> oddHeap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> evenHeap = new PriorityQueue<>(Collections.reverseOrder());

        String s = String.valueOf(num);

        // Separate digits into respective heaps based on parity
        for (char c : s.toCharArray()) {
   
            int digit = c - '0';
   
            if (digit % 2 == 0) {
   
                evenHeap.offer(digit);
            }
             else {
            
                oddHeap.offer(digit);
            }
        }

        // Reconstruct the largest number matching original parities
        int result = 0;
        
        for (char c : s.toCharArray()) {
        
            int digit = c - '0';
        
            result *= 10;
        
            if (digit % 2 == 0) {
        
                result += evenHeap.poll();
            }
             else {
            
                result += oddHeap.poll();
            }
        }

        return result;
    }
}