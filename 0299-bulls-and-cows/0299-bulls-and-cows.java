class Solution {
   
    public String getHint(String secret, String guess) {
   
        int bulls = 0;
        int cows = 0;
        
        int[] secretCount = new int[10];
        int[] guessCount = new int[10];
        
        for (int i = 0; i < secret.length(); i++) {

            int s = secret.charAt(i) - '0';
            int g = guess.charAt(i) - '0';
            
            if (s == g) bulls++;
            
            else {
                secretCount[s]++;
                guessCount[g]++;
            }
        }
        
        for (int d = 0; d < 10; d++) cows += Math.min(secretCount[d], guessCount[d]);
        
        return bulls + "A" + cows + "B";
    }
}