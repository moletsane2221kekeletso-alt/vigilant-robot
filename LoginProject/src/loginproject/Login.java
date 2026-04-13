package loginproject;

import java.util.Scanner;

public class Login {

    // --- FIELDS (data stored for each user) ---
    private final String firstName;
    private final String lastName;
    private final String username;
    private final String password;
    private final String cellPhoneNumber;

    // --- CONSTRUCTOR (packs data into the object) ---
    public Login(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // METHOD 1: checkUserName – must contain underscore and max 5 chars
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // METHOD 2: checkPasswordComplexity – length>=8, upper, digit, special
    public boolean checkPasswordComplexity() {
        if (password.length() < 8) return false;
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    // METHOD 3: checkCellPhoneNumber – must start with +27 then exactly 9 digits
    public boolean checkCellPhoneNumber() {
        // Regex source: Stack Overflow (adapted for SA +27)
        return cellPhoneNumber.matches("^\\+27[0-9]{9}$");
    }

    // METHOD 4: registerUser – returns exact error messages from assignment
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your " +
                   "username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains " +
                   "at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        return "Registration successful.";
    }

    // METHOD 5: loginUser – compares entered credentials with stored ones
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    // METHOD 6: returnLoginStatus – returns welcome or error message
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // --- MAIN METHOD with banner, menu, exception handling ---
    public static void main(String[] args) {
        // Banner
        try (Scanner scanner = new Scanner(System.in)) {
            // Banner
            System.out.println("#===========================================#");
            System.out.println("#           QUICKCHAT — REGISTER MENU         #");
            System.out.println("#===========================================#");
            System.out.println();
            
            // Menu choice with try-catch to prevent crash on letters
            int choice = 0;
            boolean valid = false;
            while (!valid) {
                System.out.println("Please select an option:");
                System.out.println("  1) Register");
                System.out.println("  2) Login");
                System.out.print("Enter your choice (1 or 2): ");
                try {
                    choice = scanner.nextInt();
                    valid = true;
                } catch (Exception e) {
                    System.out.println("Oops! Please enter a number (1 or 2).");
                    scanner.nextLine();
                }
            }
            scanner.nextLine(); // clear Enter key
            switch (choice) {
                case 1 -> {
                    System.out.println("\n-- Registration --");
                    System.out.print("First name: ");
                    String first = scanner.nextLine();
                    System.out.print("Last name: ");
                    String last = scanner.nextLine();
                    System.out.print("Username: ");
                    String uname = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();
                    System.out.print("Cell phone number (+27...): ");
                    String cell = scanner.nextLine();
                    Login user = new Login(first, last, uname, pass, cell);
                    String result = user.registerUser();
                    System.out.println(result);
                    if (result.equals("Registration successful.")) {
                        System.out.println("\n--- LOGIN ---");
                        System.out.print("Enter your username: ");
                        String loginUname = scanner.nextLine();
                        System.out.print("Enter your password: ");
                        String loginPass = scanner.nextLine();
                        System.out.println(user.returnLoginStatus(loginUname, loginPass));
                    }
                }
                case 2 -> System.out.println("Please register first (option 1).");
                default -> System.out.println("Invalid option. Please enter 1 or 2.");
            }
        }
    }
}
// remove everything below after reading
/*
 * =========================================================================
 * WHAT WAS MISSING OR WRONG IN THE CODE: and I fixed 
 * =========================================================================
 * 
 * 1. Duplicate methods – student wrote checkCellphoneNumber twice, and had
 *    duplicate code blocks. Removed duplicates.
 * 
 * 2. Broken regex – student wrote "// Check cellphone number" inside the regex
 *    string, which is a comment not allowed there. Also used wrong pattern.
 *    Fixed to "^\\+27[0-9]{9}$" for South Africa.
 * 
 * 3. No fields or constructor – student's methods were all static-like and
 *    didn't store data. Added private fields and constructor.
 * 
 * 4. Missing firstName and lastName – student only validated username, password,
 *    and cellphone. Assignment requires storing first and last name for the
 *    welcome message.
 * 
 * 5. registerUser logic was incomplete – student didn't call the check methods
 *    in the correct order, and the success message was wrong.
 *    Fixed to match assignment exactly.
 * 
 * 6. Missing returnLoginStatus method – student had a method but it returned
 *    "Login successful" / "Login failed" instead of the required welcome message.
 *    Fixed to include firstName and lastName.
 * 
 * 7. No main menu – student had a very simple main() that just tested one user.
 *    Added full menu with banner, registration, and login flow.
 * 
 * 8. No exception handling – student's main had no try-catch, would crash on
 *    wrong input. Added loop with try-catch.
 * 
 * 9. Cell phone format – student accepted any country code with 10 digits.
 *    Assignment requires EXACTLY +27 followed by 9 digits. Fixed.
 * 
 * 10. Password check method was okay but used regex – we kept similar logic but
 *     made it clearer with a loop (more beginner-friendly).
 * 
 * 11. Class name – student used UserAuthentication, but assignment expects Login.
 *     Renamed to Login for consistency.
 * 
 * 12. Main method didn't collect first name or last name – fixed.
 * 
 * 
 * 
 *
 */