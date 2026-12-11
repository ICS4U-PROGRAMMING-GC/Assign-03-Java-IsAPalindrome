import java.util.Scanner;

/**
 * Recursive palindrome checker for positive integers.
 *
 * @author Carel Gumuyire
 * @version 1.0
 * @since 2026-12-10
 */
public final class IsAPalindrome {

    // Prevent instantiation of this utility class
    private IsAPalindrome() {
    }

    /**
     * Recursively checks whether a positive integer is a palindrome.
     *
     * @param posInt the positive integer to check
     * @return true if posInt is a palindrome, false otherwise
     */
    public static boolean isAPalindrome(final long posInt) {
        // Can't have negative palindromes
        if (posInt < 0) {
            return false;
        }

        // Single digits always read the same way forward and back
        if (posInt < 10) {
            return true;
        }

        // Find the place value of the leftmost digit
        long divisor = 1;
        while (posInt / divisor >= 10) {
            divisor *= 10;
        }

        final long firstDigit = posInt / divisor;
        final long lastDigit = posInt % 10;

        // If the outer edges don't match, it's not a palindrome
        if (firstDigit != lastDigit) {
            return false;
        }

        // Chop off the first and last digits and check the rest
        final long middle = (posInt % divisor) / 10;
        return isAPalindrome(middle);
    }

    /**
     * Lets the user test numbers for palindromes repeatedly.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String again = "y";

            // Loop as long as the user wants to keep testing
            while (again.equalsIgnoreCase("y")) {
                System.out.print("Enter a positive integer: ");
                if (scanner.hasNextLong()) {
                    final long number = scanner.nextLong();
                    if (isAPalindrome(number)) {
                        System.out.println(number + " is a palindrome.");
                    } else {
                        System.out.println(number + " is not a palindrome.");
                    }
                } else {
                    System.out.println("Please enter a valid integer.");
                    scanner.next();
                }

                System.out.print("Check another number? (y/n): ");
                again = scanner.next();
            }
        }
    }
}