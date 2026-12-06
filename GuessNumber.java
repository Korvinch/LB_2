public class GuessNumber {
    public static void demo() {
        int secret = 42;
        System.out.println("Компьютер загадал число от 1 до 100. Идёт перебор...");
        for (int attempt = 1; attempt <= 100; attempt++) {
            if (attempt == secret) {
                System.out.println("Число " + secret + " угадано за " + attempt + " попыток");
                break;
            }
        }
    }
}
