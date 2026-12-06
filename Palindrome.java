public class Palindrome {
    public static boolean isPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }

    public static void demo() {
        String word = "А роза упала на лапу Азора";
        System.out.println("\"" + word + "\" — палиндром? " + isPalindrome(word));
    }
}
