import java.util.Scanner;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class StudentDashboard {
    private Scanner sc = Main.sc;
    private User currentUser;
    private Random r = new Random();

    public StudentDashboard(User user) {
        this.currentUser = user;
    }

    public void showMenu() {
        if (currentUser.getMathMarks() == 0) {
            currentUser.setMathMarks(30 + r.nextInt(70));
            currentUser.setCsMarks(30 + r.nextInt(70));
            currentUser.setDsMarks(30 + r.nextInt(70));
            currentUser.setBeeMarks(30 + r.nextInt(70));
            currentUser.setAttendance(60 + r.nextInt(40));
        }

        while (true) {
            System.out.println(Colors.CYAN + "\n===== Student Dashboard =====" + Colors.RESET);
            System.out.println(Colors.YELLOW + "1. My Details");
            System.out.println("2. My Marks");
            System.out.println("3. My Attendance");
            System.out.println("4. Manage My Courses");
            System.out.println("5. My Fees");
            System.out.println("6. My Notifications (" + currentUser.getNotifications().size() + ")");
            System.out.println("7. Change Password");
            System.out.println("8. Log Out" + Colors.RESET);
            System.out.print("Enter your choice : ");

            try {
                String choiceInput = sc.nextLine();
                if (choiceInput.trim().equalsIgnoreCase("exit")) {
                    System.out.println(Colors.YELLOW + " Logging out... Returning to Main Menu." + Colors.RESET);
                    Logger.log("LOGOUT", "Student logged out: " + currentUser.getEmail());
                    return;
                }
                int choice = Integer.parseInt(choiceInput);

                if (choice == 1) {
                    currentUser.display();
                } else if (choice == 2) {
                    showMarks();
                } else if (choice == 3) {
                    showAttendance();
                } else if (choice == 4) {
                    manageCourses();
                } else if (choice == 5) {
                    showFees();
                } else if (choice == 6) {
                    showNotifications();
                } else if (choice == 7) {
                    changePassword();
                } else if (choice == 8) {
                    System.out.println(Colors.YELLOW + " Logging out... Returning to Main Menu." + Colors.RESET);
                    Logger.log("LOGOUT", "Student logged out: " + currentUser.getEmail());
                    return;
                } else {
                    System.out.println(Colors.RED + " Invalid choice!" + Colors.RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(Colors.RED + " Invalid input! Please enter a number." + Colors.RESET);
            }
        }
    }

    private void showMarks() {
        System.out.println(Colors.YELLOW + "\n Fetching your marks..." + Colors.RESET);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println("Interrupted while fetching data.");
        }
        System.out.println(Colors.GREEN + "\n--- Your Marks ---" + Colors.RESET);
        System.out.println("Math:      " + currentUser.getMathMarks());
        System.out.println("CS:        " + currentUser.getCsMarks());
        System.out.println("DS:        " + currentUser.getDsMarks());
        System.out.println("BEE:       " + currentUser.getBeeMarks());
        System.out.println(Colors.RESET);
    }

    private void showAttendance() {
        System.out.println(Colors.YELLOW + "\n Checking your attendance..." + Colors.RESET);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println("Interrupted while fetching data.");
        }
        System.out.println(Colors.GREEN + "\n--- My Attendance ---" + Colors.RESET);
        System.out.println("Total Attendance: " + currentUser.getAttendance() + "%");
        System.out.println(Colors.RESET);
    }

    private void manageCourses() {
        System.out.println(Colors.CYAN + "\n--- Course Management ---" + Colors.RESET);
        System.out.println(Colors.YELLOW + "1. View Registered Courses");
        System.out.println("2. Register for a Course");
        System.out.println("3. Back to Dashboard" + Colors.RESET);
        System.out.print("Enter your choice: ");
        try {
            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 1) {
                System.out.println(Colors.GREEN + "\nYour Registered Courses:" + Colors.RESET);
                if (currentUser.getRegisteredCourses().isEmpty()) {
                    System.out.println(Colors.RED + " You are not registered for any courses." + Colors.RESET);
                } else {
                    for (Course course : currentUser.getRegisteredCourses()) {
                        System.out.println(" - " + course);
                    }
                }
            } else if (choice == 2) {
                registerForCourse();
            } else if (choice == 3) {
                return;
            } else {
                System.out.println(Colors.RED + " Invalid choice!" + Colors.RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(Colors.RED + " Invalid input! Please enter a number." + Colors.RESET);
        }
    }
    
    private void registerForCourse() {
        List<Course> availableCourses = new ArrayList<>();
        String branch = currentUser.getBranch();
        List<Course> branchCourses = Admin.getCoursesByBranch(branch);
        
        for (Course course : branchCourses) {
            if (!currentUser.getRegisteredCourses().contains(course)) {
                availableCourses.add(course);
            }
        }
        
        if (availableCourses.isEmpty()) {
            System.out.println(Colors.GREEN + "\nNo new courses available for your branch." + Colors.RESET);
            return;
        }

        System.out.println(Colors.CYAN + "\nAvailable Courses for " + branch + " Branch:" + Colors.RESET);
        for (int i = 0; i < availableCourses.size(); i++) {
            System.out.println((i + 1) + ". " + availableCourses.get(i));
        }
        
        System.out.print("Enter the number of the course to register: ");
        try {
            int courseChoice = Integer.parseInt(sc.nextLine());
            if (courseChoice > 0 && courseChoice <= availableCourses.size()) {
                Course selectedCourse = availableCourses.get(courseChoice - 1);
                currentUser.registerCourse(selectedCourse);
                System.out.println(Colors.GREEN + "Successfully registered for " + selectedCourse.getCourseName() + "." + Colors.RESET);
            } else {
                System.out.println(Colors.RED + "Invalid course number." + Colors.RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(Colors.RED + "Invalid input. Please enter a number." + Colors.RESET);
        }
    }

    private void showFees() {
        System.out.println(Colors.CYAN + "\n--- Fee Management ---" + Colors.RESET);
        System.out.println(Colors.YELLOW + "This payment is for your semester tuition fees and other college charges.");
        System.out.println("Payment will be processed through our secure college payment gateway." + Colors.RESET);
        System.out.println("Current outstanding balance: $" + currentUser.getBalance());
        System.out.println(Colors.YELLOW + "1. Make Payment");
        System.out.println("2. Back to Dashboard" + Colors.RESET);
        System.out.print("Enter your choice: ");
        try {
            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 1) {
                System.out.print("Enter amount to pay: $");
                double amount = Double.parseDouble(sc.nextLine());
                if (amount > 0 && amount <= currentUser.getBalance()) {
                    currentUser.setBalance(currentUser.getBalance() - amount);
                    System.out.println(Colors.GREEN + "Payment of $" + amount + " successful. Your new balance is: $" + currentUser.getBalance() + Colors.RESET);
                } else {
                    System.out.println(Colors.RED + "Invalid amount." + Colors.RESET);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println(Colors.RED + "Invalid input! Please enter a number." + Colors.RESET);
        }
    }
    
    private void showNotifications() {
        System.out.println(Colors.CYAN + "\n--- My Notifications ---" + Colors.RESET);
        if (currentUser.getNotifications().isEmpty()) {
            System.out.println(Colors.GREEN + " You have no new notifications." + Colors.RESET);
        } else {
            for (String notification : currentUser.getNotifications()) {
                System.out.println("- " + notification);
            }
            currentUser.getNotifications().clear();
        }
    }

    private void changePassword() {
        System.out.println(Colors.CYAN + "\n--- Change Password ---" + Colors.RESET);
        System.out.print("Enter your current password: ");
        String currentPassword = sc.nextLine();
        if (!currentUser.getPassword().equals(currentPassword)) {
            System.out.println(Colors.RED + " Incorrect current password!" + Colors.RESET);
            return;
        }

        while (true) {
            try {
                System.out.println(Colors.WHITE + "Password requirements:" + Colors.RESET);
                System.out.println(Colors.WHITE + "  - Must be more than 6 characters." + Colors.RESET);
                System.out.println(Colors.WHITE + "  - Must contain at least one capital letter, one small letter, one number, and one special character." + Colors.RESET);
                System.out.print("Enter New Password : ");
                String newPassword = sc.nextLine();
                if (newPassword.trim().equalsIgnoreCase("exit")) return;
                validatePassword(newPassword);
                
                System.out.print("Confirm New Password : ");
                String confirmNewPassword = sc.nextLine();
                if (confirmNewPassword.trim().equalsIgnoreCase("exit")) return;

                if (!newPassword.equals(confirmNewPassword)) {
                    System.out.println(Colors.RED + " Passwords do not match. Please try again." + Colors.RESET);
                    continue;
                }
                
                currentUser.setPassword(newPassword);
                System.out.println(Colors.GREEN + " Password changed successfully!" + Colors.RESET);
                Logger.log("PASSWORD_CHANGE", "Password changed for user: " + currentUser.getEmail());
                return;

            } catch (InvalidPasswordException e) {
                System.out.println(Colors.RED +  e.getMessage() + Colors.RESET);
            }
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