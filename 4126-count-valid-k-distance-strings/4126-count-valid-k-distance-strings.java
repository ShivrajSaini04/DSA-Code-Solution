class Solution {
    public int countValidStrings(int n, int k) {
        long count = 1;
        int mod = 1_000_000_007;

        for (int i=1;i<=k;i++) count = ( count * 26) % mod;

        for (int i=1;i<=n-k;i++) count = ( count * 25) % mod;

        return (int)count;
    }
}