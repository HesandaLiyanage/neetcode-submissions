class Solution {
    public int countPrimes(int n) {
        boolean[] composite = new boolean[n];
        int count = 0;

        for (int i = 2; i < n ; i++) {
            if (!composite[i]) {
                count++;
            }
            for (int k = 2; k * i < n; k++) { 
                composite[k*i] = true;
            }
        }
        return count;
    }
}