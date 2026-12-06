public class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a * b; // ОШИБКА: вместо деления выполняется умножение
    }

    public static void demo() {
        System.out.println("Калькулятор: 2 + 3 = " + add(2, 3));
        System.out.println("Калькулятор: 7 - 4 = " + subtract(7, 4));
        System.out.println("Калькулятор: 3 * 6 = " + multiply(3, 6));
        System.out.println("Калькулятор: 10 / 2 = " + divide(10, 2));
    }
}
