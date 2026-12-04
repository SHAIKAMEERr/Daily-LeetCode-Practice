class Solution {
    
    public int minimumPushes(String word) {
    
        int n = word.length();
    
        int totalPushes = 0;
    
        int costPerPush = 1;

        for (int i = 0; i < n / 8; i++) {

            totalPushes += 8 * costPerPush;

            costPerPush++;
        }

        totalPushes += (n % 8) * costPerPush;

        return totalPushes;
    }
}