class Solution {
    public int reverseBits(int n) {

        int ans = 0;

        for(int i = 0; i < 32; i++) {
            int rem = n % 2;
            ans = ans * 2 + rem;
            n = n >>> 1;
        }

        return ans;
    }
}