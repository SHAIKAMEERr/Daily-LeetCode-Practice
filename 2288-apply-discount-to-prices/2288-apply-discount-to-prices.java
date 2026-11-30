class Solution {
 
    public String discountPrices(String sentence, int discount) {
 
        String[] words = sentence.split(" ");
 
        double factor = (100.0 - discount) / 100.0;

        for (int i = 0; i < words.length; i++) {
 
            if (isValidPrice(words[i])) {
 
                long price = Long.parseLong(words[i].substring(1));
 
                double discounted = price * factor;
 
                words[i] = String.format("$%.2f", discounted);
            }
        }

        return String.join(" ", words);
    }

    private boolean isValidPrice(String word) {
 
        if (word.length() < 2 || word.charAt(0) != '$') {
 
            return false;
        }
 
        for (int i = 1; i < word.length(); i++) {
 
            if (!Character.isDigit(word.charAt(i))) {
 
                return false;
            }
        }
 
        return true;
    }
}