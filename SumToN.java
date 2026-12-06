public class SumToN {
    public static int sum(int n) {
        int result = 0;
        for (int i = 1; i <= n; i++) {
            result += i;
        }
        return result;
    }

    public static void demo() {
        System.out.println("Сумма чисел от 1 до 100 = " + sum(100));
    }
}
