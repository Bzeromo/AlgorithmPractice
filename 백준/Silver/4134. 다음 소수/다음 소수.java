import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    private static final long[] BASES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < tc; i++) {
            long n = Long.parseLong(br.readLine());

            if (n < 2) {
                n = 2;
            } else if (n > 2 && n % 2 == 0) {
                n++;
            }

            while (!isPrime(n)) {
                n += 2;
            }

            sb.append(n).append('\n');
        }

        System.out.print(sb);
    }

    private static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }

        if (n == 2 || n == 3) {
            return true;
        }

        if (n % 2 == 0) {
            return false;
        }

        long d = n - 1;
        int s = 0;

        while ((d & 1) == 0) {
            d >>= 1;
            s++;
        }

        for (long base : BASES) {
            if (base >= n) {
                continue;
            }

            if (!millerRabin(n, d, s, base)) {
                return false;
            }
        }

        return true;
    }

    private static boolean millerRabin(long n, long d, int s, long base) {
        long x = modPow(base, d, n);

        if (x == 1 || x == n - 1) {
            return true;
        }

        for (int i = 1; i < s; i++) {
            x = modMultiply(x, x, n);

            if (x == n - 1) {
                return true;
            }
            if (x == 1) {
                return false;
            }
        }

        return false;
    }

    private static long modPow(long base, long exponent, long mod) {
        long result = 1;
        base %= mod;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = modMultiply(result, base, mod);
            }
            base = modMultiply(base, base, mod);
            exponent >>= 1;
        }

        return result;
    }

    private static long modMultiply(long a, long b, long mod) {
        long result = 0;
        a %= mod;

        while (b > 0) {
            if ((b & 1) == 1) {
                result += a;
                if (result >= mod) {
                    result -= mod;
                }
            }

            a += a;
            if (a >= mod) {
                a -= mod;
            }

            b >>= 1;
        }

        return result;
    }
}