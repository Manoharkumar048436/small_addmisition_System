import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Register register = new Register();
    public static LoginPage loginPage = new LoginPage();
    public static Admin adminPage = new Admin();

    public static void main(String[] args) {
        // Sample data for demonstration
        Register.users.add(new User("Alice", "alice@gmail.com", "9876543210", "Password@123", 22, "Hyderabad, 500001", "Female", "CS"));
        Register.users.add(new User("Bob", "bob@gmail.com", "9876543210", "Pass@123", 21, "Chennai, 600001", "Male", "IT"));
        Register.users.get(1).setRejected(true);
        Register.users.get(2).setVerified(true);
        Register.users.get(2).addNotification("Welcome to the college!");
        
        while (true) {
            System.out.println(Colors.CYAN + "=== College Admission Portal ===" + Colors.RESET);
            System.out.println(Colors.YELLOW + "1. Register as a New Student");
            System.out.println("2. Student Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit" + Colors.RESET);
            System.out.print("Enter your choice: ");
            try {
                String input = sc.nextLine();
                if (input.trim().equalsIgnoreCase("exit")) {
                    System.out.println(Colors.YELLOW + "Returning to Main Menu..." + Colors.RESET);
                    continue;
                }
                int ch = Integer.parseInt(input);

                if (ch == 1) {
                    register.register();
                } else if (ch == 2) {
                    loginPage.login();
                } else if (ch == 3) {
                    adminPage.login();
                } else if (ch == 4) {
                    System.out.println(Colors.YELLOW + "Exiting the portal. Thank you!" + Colors.RESET);
                    break;
                } else {
                    System.out.println(Colors.RED + "Invalid choice! Please enter 1, 2, 3, or 4." + Colors.RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(Colors.RED + "Invalid input! Please enter a number." + Colors.RESET);
            }
        }
        sc.close();
    }

    public static void showLoadingBar() {
        System.out.print(Colors.YELLOW + "Loading... " + Colors.RESET);
        for (int i = 0; i <= 100; i += 10) {
            System.out.print(i + "% ");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(Colors.GREEN + "Complete!" + Colors.RESET);
        clearScreen();
    }

    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            // Do nothing, just continue without clearing
        }
    }
}