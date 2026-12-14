public class RecursiveAlgorithms {

    // ---- Faktorial ----
    public static long factorialRec(int n) {
        if (n < 0) throw new IllegalArgumentException("n >= 0 bo'lishi kerak");
        if (n <= 1) return 1;
        return n * factorialRec(n - 1);
    }

    public static long factorialIter(int n) {
        if (n < 0) throw new IllegalArgumentException("n >= 0 bo'lishi kerak");
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    // ---- Fibonacci ----
    public static long fibRec(int n) {
        if (n < 0) throw new IllegalArgumentException("n >= 0 bo'lishi kerak");
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    public static long fibIter(int n) {
        if (n < 0) throw new IllegalArgumentException("n >= 0 bo'lishi kerak");
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    // ---- Raqamlar yig'indisi ----
    public static int digitSumRec(long n) {
        n = Math.abs(n);
        if (n < 10) return (int) n;
        return (int) (n % 10) + digitSumRec(n / 10);
    }

    public static int digitSumIter(long n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // ---- Sonni teskari yozish ----
    public static long reverseRec(long n) {
        boolean negative = n < 0;
        long res = reverseHelper(Math.abs(n), 0);
        return negative ? -res : res;
    }

    private static long reverseHelper(long n, long acc) {
        if (n == 0) return acc;
        return reverseHelper(n / 10, acc * 10 + n % 10);
    }

    public static long reverseIter(long n) {
        boolean negative = n < 0;
        n = Math.abs(n);
        long rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return negative ? -rev : rev;
    }

    // ---- Rekursiv va iterativ usullarni taqqoslash ----
    static void compareRecursiveAndIterative() {
        System.out.println("--- Rekursiv va iterativ taqqoslash ---");

        int n = 20;
        long t = System.nanoTime();
        long r1 = factorialRec(n);
        long timeRec = System.nanoTime() - t;
        t = System.nanoTime();
        long r2 = factorialIter(n);
        long timeIter = System.nanoTime() - t;
        System.out.printf("Faktorial(%d): rekursiv=%d (%d ns), iterativ=%d (%d ns)%n",
                n, r1, timeRec, r2, timeIter);

        int f = 35;
        t = System.nanoTime();
        long f1 = fibRec(f);
        timeRec = System.nanoTime() - t;
        t = System.nanoTime();
        long f2 = fibIter(f);
        timeIter = System.nanoTime() - t;
        System.out.printf("Fibonacci(%d): rekursiv=%d (%.2f ms), iterativ=%d (%.4f ms)%n",
                f, f1, timeRec / 1e6, f2, timeIter / 1e6);

        long num = 9876543210L;
        System.out.println("Raqamlar yig'indisi: rek=" + digitSumRec(num)
                + ", iter=" + digitSumIter(num));
        System.out.println("Teskari: rek=" + reverseRec(num)
                + ", iter=" + reverseIter(num));

        System.out.println("\nXulosa:");
        System.out.println("- Rekursiv: kod qisqa va tushunarli, lekin stek xotirasini ishlatadi;");
        System.out.println("  Fibonacci'da takroriy hisoblar tufayli juda sekin (O(2^n)).");
        System.out.println("- Iterativ: tezroq va xotirani kam ishlatadi (Fibonacci uchun O(n)).");
    }

    public static void main(String[] args) {
        System.out.println("--- Rekursiv algoritmlar ---");
        System.out.println("5! = " + factorialRec(5));
        System.out.println("Fibonacci(10) = " + fibRec(10));
        System.out.println("12345 raqamlari yig'indisi = " + digitSumRec(12345));
        System.out.println("12345 teskarisi = " + reverseRec(12345));
        System.out.println();
        compareRecursiveAndIterative();
    }
}
