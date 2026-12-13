class Solution {
    
    public String shiftingLetters(String s, int[] shifts) {
    
        char[] chars = s.toCharArray();
    
        int totalShift = 0;

        for (int i = chars.length - 1; i >= 0; i--) {
           
            totalShift = (totalShift + shifts[i]) % 26;
           
            chars[i] = (char) ((chars[i] - 'a' + totalShift) % 26 + 'a');
        }

        return new String(chars);
    }
}
