class Solution {
    public double myPow(double x, int n) {
        long N = n;
        boolean neg = N < 0;
        if (neg) {
            N = -N;
        }

        double res = 1.0;
        while (N > 0) {
            if (N % 2 == 1) {
                res *= x;
            }
            x *= x;
            N /= 2;
        }

        return neg ? 1.0 / res : res;
    }
}