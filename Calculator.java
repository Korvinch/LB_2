public class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static void demo() {
        System.out.println("Калькулятор: 2 + 3 = " + add(2, 3));
        System.out.println("Калькулятор: 7 - 4 = " + subtract(7, 4));
    }
}
