import java.util.Scanner;

/*
 * =====================================================
 *   PROJECT: Password Strength Checker
 *   LANGUAGE: Java
 *   DESCRIPTION: This program checks how strong a
 *                password is based on certain rules.
 * =====================================================
 */

public class PasswordChecker {

    // -----------------------------------------------
    // METHOD 1: Check the length of the password
    // A good password should have at least 8 characters
    // -----------------------------------------------
    public static boolean hasGoodLength(String password) {
        return password.length() >= 8;
    }

    // -----------------------------------------------
    // METHOD 2: Check if password has an UPPERCASE letter
    // Example: A, B, C ... Z
    // -----------------------------------------------
    public static boolean hasUpperCase(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    // -----------------------------------------------
    // METHOD 3: Check if password has a LOWERCASE letter
    // Example: a, b, c ... z
    // -----------------------------------------------
    public static boolean hasLowerCase(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }
        return false;
    }

    // -----------------------------------------------
    // METHOD 4: Check if password has a DIGIT (number)
    // Example: 0, 1, 2 ... 9
    // -----------------------------------------------
    public static boolean hasDigit(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    // -----------------------------------------------
    // METHOD 5: Check if password has a SPECIAL CHARACTER
    // Example: @, #, $, !, %, &, *
    // -----------------------------------------------
    public static boolean hasSpecialChar(String password) {
        String specialChars = "!@#$%^&*()_+-=[]{}|;':\",./<>?";
        for (char c : password.toCharArray()) {
            if (specialChars.contains(String.valueOf(c))) {
                return true;
            }
        }
        return false;
    }

    // -----------------------------------------------
    // METHOD 6: Calculate strength score (0 to 5)
    // Each condition passed = +1 point
    // -----------------------------------------------
    public static int getStrengthScore(String password) {
        int score = 0;

        if (hasGoodLength(password))  score++;
        if (hasUpperCase(password))   score++;
        if (hasLowerCase(password))   score++;
        if (hasDigit(password))       score++;
        if (hasSpecialChar(password)) score++;

        return score;
    }

    // -----------------------------------------------
    // METHOD 7: Convert score to strength label
    // -----------------------------------------------
    public static String getStrengthLabel(int score) {
        if (score <= 1) return "❌ Very Weak";
        if (score == 2) return "⚠️  Weak";
        if (score == 3) return "🟡 Moderate";
        if (score == 4) return "🟢 Strong";
        return                 "✅ Very Strong";
    }

    // -----------------------------------------------
    // METHOD 8: Print a visual strength bar
    // Example: [████░░░░░░] 40%
    // -----------------------------------------------
    public static void printStrengthBar(int score) {
        int total = 5;
        int filled = score;
        int empty  = total - filled;

        System.out.print("  Strength Bar : [");
        for (int i = 0; i < filled; i++) System.out.print("█");
        for (int i = 0; i < empty;  i++) System.out.print("░");
        System.out.println("] " + (score * 20) + "%");
    }

    // -----------------------------------------------
    // METHOD 9: Give improvement suggestions
    // -----------------------------------------------
    public static void printSuggestions(String password) {
        System.out.println("\n  📋 Suggestions to improve your password:");

        if (!hasGoodLength(password))
            System.out.println("   → Use at least 8 characters");

        if (!hasUpperCase(password))
            System.out.println("   → Add at least one UPPERCASE letter (A-Z)");

        if (!hasLowerCase(password))
            System.out.println("   → Add at least one lowercase letter (a-z)");

        if (!hasDigit(password))
            System.out.println("   → Add at least one number (0-9)");

        if (!hasSpecialChar(password))
            System.out.println("   → Add at least one special character (!@#$%...)");

        if (getStrengthScore(password) == 5)
            System.out.println("   → Your password is perfect! Nothing to improve. 🎉");
    }

    // -----------------------------------------------
    // MAIN METHOD: This is where the program starts
    // -----------------------------------------------
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("       🔐 PASSWORD STRENGTH CHECKER 🔐     ");
        System.out.println("============================================");

        // Keep running until the user types 'exit'
        while (true) {
            System.out.print("\n  Enter a password (or type 'exit' to quit): ");
            String password = scanner.nextLine();

            // Stop the loop if user types exit
            if (password.equalsIgnoreCase("exit")) {
                System.out.println("\n  👋 Goodbye! Stay safe online.\n");
                break;
            }

            // Don't allow empty input
            if (password.isEmpty()) {
                System.out.println("  ⚠️  Password cannot be empty. Try again.");
                continue;
            }

            // --- Calculate and display results ---
            int score = getStrengthScore(password);
            String label = getStrengthLabel(score);

            System.out.println("\n--------------------------------------------");
            System.out.println("  Password   : " + password);
            System.out.println("  Length     : " + password.length() + " characters");
            System.out.println("  Score      : " + score + " / 5");
            System.out.println("  Strength   : " + label);
            printStrengthBar(score);

            // --- Show which conditions are met ---
            System.out.println("\n  📊 Conditions Check:");
            System.out.println("   Length ≥ 8    : " + (hasGoodLength(password)  ? "✅ Yes" : "❌ No"));
            System.out.println("   Uppercase (A-Z): " + (hasUpperCase(password)   ? "✅ Yes" : "❌ No"));
            System.out.println("   Lowercase (a-z): " + (hasLowerCase(password)   ? "✅ Yes" : "❌ No"));
            System.out.println("   Digit (0-9)    : " + (hasDigit(password)       ? "✅ Yes" : "❌ No"));
            System.out.println("   Special Char   : " + (hasSpecialChar(password) ? "✅ Yes" : "❌ No"));

            // --- Print suggestions ---
            printSuggestions(password);
            System.out.println("--------------------------------------------");
        }

        scanner.close();
    }
}
