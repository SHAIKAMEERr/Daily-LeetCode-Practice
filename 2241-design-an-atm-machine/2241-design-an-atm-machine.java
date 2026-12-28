class ATM {
    
    private final int[] denominations = {20, 50, 100, 200, 500};
    private final long[] bank = new long[5];

    public ATM() {
    }

    public void deposit(int[] banknotesCount) {
        
        for (int i = 0; i < 5; i++) bank[i] += banknotesCount[i];
        
    }

    public int[] withdraw(int amount) {
        
        int[] dispensed = new int[5];

        for (int i = 4; i >= 0; i--) {

            dispensed[i] = (int) Math.min(bank[i], amount / denominations[i]);
            amount -= dispensed[i] * denominations[i];
        }

        if (amount > 0) return new int[]{-1};

        for (int i = 0; i < 5; i++) bank[i] -= dispensed[i];

        return dispensed;
    }
}