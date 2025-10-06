import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Register {
    public static List<User> users = new ArrayList<>();
    private Scanner sc = Main.sc;
    private static final String[] VALID_BRANCHES = {"CS", "IT", "ECE", "MECH"};

    static {
        users.add(new User("Manu", "Mano123@gmail.com", "9876543210", "Manu@123", 22, "Hyderabad, 500001", "Male", "CS"));
        users.get(0).setVerified(true);
    }

    public void register() {
        String name, email, number, password, confirmPassword, address, gender, branch;
        int age;

        System.out.print("Enter Full Name : ");
        name = sc.nextLine();
        if (name.trim().equalsIgnoreCase("exit")) {
            return;
        }

        while (true) {
            try {
                System.out.print("Enter Email : ");
                email = sc.nextLine();
                if (email.trim().equalsIgnoreCase("exit")) return;
                if (isEmailExists(email)) {
                    throw new InvalidEmailException("Email already registered. Please use a different one.");
                }
                validateEmail(email);
                break;
            } catch (InvalidEmailException e) {
                System.out.println(Colors.RED + e.getMessage() + Colors.RESET);
            }
        }
        
        while(true) {
            System.out.print("Enter Mobile Number : ");
            number = sc.nextLine();
            if (number.trim().equalsIgnoreCase("exit")) return;
            if (!isValidMobileNumber(number)) {
                System.out.println(Colors.RED + " Invalid mobile number! It must be 10 digits and start with 6, 7, 8, or 9." + Colors.RESET);
                continue;
            }
            break;
        }

        while (true) {
            try {
                System.out.println(Colors.WHITE + "Password requirements:" + Colors.RESET);
                System.out.println(Colors.WHITE + "  - Must be more than 6 characters." + Colors.RESET);
                System.out.println(Colors.WHITE + "  - Must contain at least one capital letter, one small letter, one number, and one special character." + Colors.RESET);
                System.out.print("Enter Password : ");
                password = sc.nextLine();
                if (password.trim().equalsIgnoreCase("exit")) return;
                validatePassword(password);
                System.out.print("Confirm Password : ");
                confirmPassword = sc.nextLine();
                if (confirmPassword.trim().equalsIgnoreCase("exit")) return;
                if (!password.equals(confirmPassword)) {
                    System.out.println(Colors.RED + " Passwords do not match. Please try again." + Colors.RESET);
                    continue;
                }
                break;
            } catch (InvalidPasswordException e) {
                System.out.println(Colors.RED +  e.getMessage() + Colors.RESET);
            }
        }
        
        while(true) {
            System.out.print("Enter Age (18-24): ");
            String ageInput = sc.nextLine();
            if (ageInput.trim().equalsIgnoreCase("exit")) return;
            try {
                age = Integer.parseInt(ageInput);
                if (age < 19 || age > 24) {
                    System.out.println(Colors.RED + " Invalid age! Age must be between 20 and 24." + Colors.RESET);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println(Colors.RED + " Invalid input! Please enter a number for age." + Colors.RESET);
            }
        }

        while(true) {
            System.out.print("Enter Address (with a 6-digit pincode at the end): ");
            address = sc.nextLine();
            if (address.trim().equalsIgnoreCase("exit")) return;
            if (!isValidAddress(address)) {
                System.out.println(Colors.RED + " Invalid address! It must end with a 6-digit pincode." + Colors.RESET);
                continue;
            }
            break;
        }

        while(true) {
            System.out.print("Enter Gender (Male/Female): ");
            gender = sc.nextLine();
            if (gender.trim().equalsIgnoreCase("exit")) return;
            if (!gender.equalsIgnoreCase("male") && !gender.equalsIgnoreCase("female")) {
                System.out.println(Colors.RED + " Invalid gender! Please enter 'Male' or 'Female'." + Colors.RESET);
                continue;
            }
            break;
        }
        
        while(true) {
            System.out.println(Colors.WHITE + "Available Branches: CS, IT, ECE, MECH" + Colors.RESET);
            System.out.print("Enter Branch : ");
            branch = sc.nextLine().toUpperCase();
            if (branch.trim().equalsIgnoreCase("exit")) return;
            if (isValidBranch(branch)) {
                break;
            } else {
                System.out.println(Colors.RED + " Invalid branch! Please choose from the list." + Colors.RESET);
            }
        }

        User u = new User(name, email, number, password, age, address, gender, branch);
        users.add(u);

        System.out.println(Colors.GREEN + "\n Student Registered Successfully! Please wait for admin to verify your details." + Colors.RESET);
        Logger.log("REGISTER", "New student registered: " + email);
    }
    
    private boolean isEmailExists(String email) {
        for (User u : users) {
            if (u.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidMobileNumber(String number) {
        return number.matches("[6-9]\\d{9}");
    }

    private boolean isValidAddress(String address) {
        return address.matches(".*\\s\\d{6}$");
    }

    private boolean isValidBranch(String branch) {
        for (String validBranch : VALID_BRANCHES) {
            if (validBranch.equalsIgnoreCase(branch)) {
                return true;
            }
        }
        return false;
    }

    private void validateEmail(String email) throws InvalidEmailException {
        if (!email.contains("@gmail.com")) {
            throw new InvalidEmailException("Email must contain '@gmail.com'");
        }
    }

    private void validatePassword(String password) throws InvalidPasswordException {
        if (password.length() <= 6) {
            throw new InvalidPasswordException("Password must be more than 6 characters");
        }
        if (!password.matches(".*[a-z].*")) {
            throw new InvalidPasswordException("Password must contain a small letter");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new InvalidPasswordException("Password must contain an uppercase letter");
        }
        if (!password.matches(".*\\d.*")) {
            throw new InvalidPasswordException("Password must contain a digit");
        }
        if (!password.matches(".*[^a-zA-Z0-9].*")) {
            throw new InvalidPasswordException("Password must contain a special character");
        }
    }
}