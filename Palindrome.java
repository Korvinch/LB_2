public class Palindrome {
    public static boolean isPalindrome(String s) {
        String normalized = s.replaceAll("[^\\p{L}]", "").toLowerCase();
        String reversed = new StringBuilder(normalized).reverse().toString();
        return normalized.equals(reversed);
    }

    public static void demo() {
        String word = "А роза упала на лапу Азора";
        System.out.println("\"" + word + "\" — палиндром? " + isPalindrome(word));
    }
}
