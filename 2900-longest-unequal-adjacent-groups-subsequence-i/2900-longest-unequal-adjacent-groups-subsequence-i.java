class Solution {
    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        List<String> result = new ArrayList<>();
        
        // Always include the first element
        result.add(words[0]);
        int prevGroup = groups[0];
        
        for (int i = 1; i < words.length; i++) {
            // Pick the word whenever the group alternates
            if (groups[i] != prevGroup) {
                result.add(words[i]);
                prevGroup = groups[i];
            }
        }
        
        return result;
    }
}
