class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = A / gcd(A, B) * B;
        long ac = A / gcd(A, C) * C;
        long bc = B / gcd(B, C) * C;
        long abc = ab / gcd(ab, C) * C;

        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = (lo + hi) >>> 1;
            long cnt = mid / A + mid / B + mid / C - mid / ab - mid / ac - mid / bc + mid / abc;
            if (cnt >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int) lo;
    }

    private static long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
}