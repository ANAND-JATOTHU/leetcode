class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        // false = prime, true = composite (avoids Arrays.fill(true) overhead)
        boolean[] isComposite = new boolean[n];
        int count = 1; // Counts prime 2

        // Check only odd numbers starting from 3
        for (int i = 3; i <= (n - 1) / i; i += 2) {
            if (!isComposite[i]) {
                // Step by 2 * i to stay on odd multiples only
                for (int j = i * i; j < n; j += i * 2) {
                    isComposite[j] = true;
                }
            }
        }

        for (int i = 3; i < n; i += 2) {
            if (!isComposite[i]) {
                count++;
            }
        }

        return count;
    }
}