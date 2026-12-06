public class GuessNumber {
    public static void demo() {
        int secret = 42;
        System.out.println("Компьютер загадал число от 1 до 100. Бинарный поиск...");
        int low = 1, high = 100, attempts = 0;
        while (low <= high) {
            int guess = (low + high) / 2;
            attempts++;
            if (guess == secret) {
                System.out.println("Число " + secret + " угадано за " + attempts + " попыток");
                break;
            } else if (guess < secret) {
                System.out.println("Попытка " + attempts + ": " + guess + " — загаданное число больше");
                low = guess + 1;
            } else {
                System.out.println("Попытка " + attempts + ": " + guess + " — загаданное число меньше");
                high = guess - 1;
            }
        }
    }
}
