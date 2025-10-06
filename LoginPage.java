import java.util.*;

public class LoginPage {
    Scanner sc = Main.sc;

    public void login() {
        while (true) {
            System.out.println(Colors.CYAN + "--- Student Login ---" + Colors.RESET);
            System.out.println(Colors.YELLOW + "1. Login");
            System.out.println("2. Forgot Password");
            System.out.println("3. Back to Main Menu" + Colors.RESET);
            System.out.print("Enter choice : ");
            String chInput = sc.nextLine();
            if (chInput.trim().equalsIgnoreCase("exit")) {
                System.out.println(Colors.YELLOW + "Returning to Main Menu..." + Colors.RESET);
                return;
            }

            try {
                int ch = Integer.parseInt(chInput);
                if (ch == 1) {
                    if (performLogin()) {
                        break;
                    }
                } else if (ch == 2) {
                    forgotPassword();
                } else if (ch == 3) {
                    System.out.println(Colors.YELLOW + "Returning to Main Menu..." + Colors.RESET);
                    return;
                } else {
                    System.out.println(Colors.RED + "Invalid choice!" + Colors.RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(Colors.RED + "Invalid input! Please enter a number." + Colors.RESET);
            }
        }
    }

    private boolean performLogin() {
        System.out.print("Enter Email : ");
        String email = sc.nextLine();
        if (email.trim().equalsIgnoreCase("exit")) return true;
        System.out.print("Enter Password : ");
        String password = sc.nextLine();
        if (password.trim().equalsIgnoreCase("exit")) return true;

        User loggedIn = null;
        for (User u : Register.users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                loggedIn = u;
                break;
            }
        }

        if (loggedIn == null) {
            System.out.println(Colors.RED + "Invalid email or password!" + Colors.RESET);
            Logger.log("LOGIN_FAIL", "Failed login attempt for email: " + email);
            return false;
        } else if (loggedIn.isRejected()) {
            System.out.println(Colors.RED + "Admin has rejected your application. You cannot log in." + Colors.RESET);
            Logger.log("LOGIN_FAIL", "Rejected user attempted to log in: " + email);
            return false;
        } else if (!loggedIn.isVerified()) {
            System.out.println(Colors.YELLOW + "Your account is pending. Admin has not yet verified your details." + Colors.RESET);
            Logger.log("LOGIN_FAIL", "Pending user attempted to log in: " + email);
            return false;
        } else if (loggedIn.getPassword().equals(password)) {
            System.out.println(Colors.GREEN + "Login Successful! Welcome, " + loggedIn.getName() + "!" + Colors.RESET);
            Logger.log("LOGIN_SUCCESS", "User logged in: " + loggedIn.getEmail());
            Main.showLoadingBar();
            StudentDashboard dashboard = new StudentDashboard(loggedIn);
            dashboard.showMenu();
            return true;
        } else {
            System.out.println(Colors.RED + "Invalid email or password!" + Colors.RESET);
            Logger.log("LOGIN_FAIL", "Incorrect password for user: " + email);
            return false;
        }
    }

    private void forgotPassword() {
        System.out.print("Enter your registered email: ");
        String email = sc.nextLine();
        if (email.trim().equalsIgnoreCase("exit")) return;

        User foundUser = null;
        for (User u : Register.users) {
            if (u.getEmail().equals(email)) {
                foundUser = u;
                break;
            }
        }

        if (foundUser != null) {
            System.out.println(Colors.GREEN + "Your password is: " + foundUser.getPassword() + Colors.RESET);
        } else {
            System.out.println(Colors.RED + "Email not found. Please try again or register a new account." + Colors.RESET);
        }
    }
}