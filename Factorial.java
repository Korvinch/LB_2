public class Factorial {
    public static long iterative(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void demo() {
        System.out.println("5! (итеративно) = " + iterative(5));
    }
}
