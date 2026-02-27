import java.util.Scanner;

public class PalindromeCheckerApp {

    // UC1 – Welcome Message
    public static void showWelcomeMessage() {
        System.out.println("=====================================");
        System.out.println("   Welcome to Palindrome Checker App ");
        System.out.println("=====================================");
    }

    // UC2 – Hardcoded Palindrome Check
    public static void hardcodedPalindromeCheck() {
        String word = "madam";

        if (isPalindrome(word)) {
            System.out.println("Hardcoded Check: \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("Hardcoded Check: \"" + word + "\" is NOT a Palindrome.");
        }
    }

    // UC3 – Dynamic Input Palindrome Check
    public static void userInputPalindromeCheck() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word to check: ");
        String input = scanner.nextLine();

        if (isPalindrome(input)) {
            System.out.println("\"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("\"" + input + "\" is NOT a Palindrome.");
        }
    }

    // Common Method Used for All Use Cases
    public static boolean isPalindrome(String text) {

        // Remove spaces and convert to lowercase
        text = text.replaceAll("\\s+", "").toLowerCase();

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Main Method
    public static void main(String[] args) {

        showWelcomeMessage();           // UC1
        hardcodedPalindromeCheck();     // UC2
        userInputPalindromeCheck();     // UC3

    }
}