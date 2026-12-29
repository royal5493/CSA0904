/**
 * CSA0904 - Programming in Java | Session 5 - Lab Exp 10
 * Check whether an integer is a palindrome WITHOUT converting it to a String.
 * Student: N.Jashwanth Royal | Register No: 192424256
 */
public class Exp10_PalindromeNumber {

    public static boolean isPalindrome(int n) {
        if (n < 0) return false;
        int original = n;
        int reversed = 0;
        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Exp 10: Palindrome Number (No String Conversion) ===");
        int[] testCases = {121, 12321, 1234, 0, 1001, -121, 98789};
        for (int num : testCases) {
            System.out.printf("  %6d -> %s%n", num, isPalindrome(num) ? "Palindrome" : "Not a Palindrome");
        }
    }
}
