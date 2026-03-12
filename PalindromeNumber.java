public class PalindromeNumber {

    public static boolean isPalindrome(int number) {
        if (number < 0) return false;

        int original = number;
        int reversed = 0;

        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        int[] testNumbers = {121, 123, 1221, 12321, -121, 0};

        for (int num : testNumbers) {
            System.out.println(num + " -> " + (isPalindrome(num) ? "Palindrome" : "Not a Palindrome"));
        }
    }
}
