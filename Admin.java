import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Admin {
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "Admin@123";
    private Scanner sc = Main.sc;
    private static Map<String, List<Course>> branchCourses = new HashMap<>();

    static {
        // Add 9 sample courses for each branch
        List<Course> csCourses = new ArrayList<>();
        csCourses.add(new Course("CS101", "Introduction to Programming", 3));
        csCourses.add(new Course("CS102", "Data Structures", 4));
        csCourses.add(new Course("CS103", "Algorithms", 4));
        csCourses.add(new Course("CS104", "Database Management Systems", 3));
        csCourses.add(new Course("CS105", "Operating Systems", 4));
        csCourses.add(new Course("CS106", "Computer Networks", 4));
        csCourses.add(new Course("CS107", "Software Engineering", 3));
        csCourses.add(new Course("CS108", "Web Development", 3));
        csCourses.add(new Course("CS109", "Machine Learning", 5));
        branchCourses.put("CS", csCourses);
        
        List<Course> itCourses = new ArrayList<>();
        itCourses.add(new Course("IT101", "IT Fundamentals", 3));
        itCourses.add(new Course("IT102", "Information Security", 4));
        itCourses.add(new Course("IT103", "Cloud Computing", 4));
        itCourses.add(new Course("IT104", "Data Analytics", 3));
        itCourses.add(new Course("IT105", "Network Administration", 4));
        itCourses.add(new Course("IT106", "Enterprise Systems", 4));
        itCourses.add(new Course("IT107", "UX/UI Design", 3));
        itCourses.add(new Course("IT108", "Mobile Application Development", 3));
        itCourses.add(new Course("IT109", "Cyber Forensics", 5));
        branchCourses.put("IT", itCourses);
        
        List<Course> eceCourses = new ArrayList<>();
        eceCourses.add(new Course("EC101", "Circuit Analysis", 3));
        eceCourses.add(new Course("EC102", "Digital Electronics", 4));
        eceCourses.add(new Course("EC103", "Analog Communication", 4));
        eceCourses.add(new Course("EC104", "Microprocessors", 3));
        eceCourses.add(new Course("EC105", "Control Systems", 4));
        eceCourses.add(new Course("EC106", "Signal Processing", 4));
        eceCourses.add(new Course("EC107", "VLSI Design", 3));
        eceCourses.add(new Course("EC108", "Power Electronics", 3));
        eceCourses.add(new Course("EC109", "Embedded Systems", 5));
        branchCourses.put("ECE", eceCourses);
        
        List<Course> mechCourses = new ArrayList<>();
        mechCourses.add(new Course("ME101", "Engineering Mechanics", 3));
        mechCourses.add(new Course("ME102", "Thermodynamics", 4));
        mechCourses.add(new Course("ME103", "Fluid Mechanics", 4));
        mechCourses.add(new Course("ME104", "Machine Design", 3));
        mechCourses.add(new Course("ME105", "Heat Transfer", 4));
        mechCourses.add(new Course("ME106", "Manufacturing Processes", 4));
        mechCourses.add(new Course("ME107", "Robotics", 3));
        mechCourses.add(new Course("ME108", "Automobile Engineering", 3));
        mechCourses.add(new Course("ME109", "Finite Element Analysis", 5));
        branchCourses.put("MECH", mechCourses);
    }
    
    public static List<Course> getCoursesByBranch(String branch) {
        return branchCourses.getOrDefault(branch, new ArrayList<>());
    }

    public void login() {
        System.out.println(Colors.CYAN + "\n=== Admin Login ===" + Colors.RESET);
        System.out.print("Enter Username : ");
        String username = sc.nextLine();
        if (username.trim().equalsIgnoreCase("exit")) return;
        System.out.print("Enter Password : ");
        String password = sc.nextLine();
        if (password.trim().equalsIgnoreCase("exit")) return;

        if (username.equals(ADMIN_USER) && password.equals(ADMIN_PASS)) {
            System.out.println(Colors.GREEN + " Admin Login Successful!" + Colors.RESET);
            Logger.log("ADMIN_LOGIN", "Admin logged in successfully.");
            Main.showLoadingBar();
            adminMenu();
        } else {
            System.out.println(Colors.RED + " Invalid credentials!" + Colors.RESET);
            Logger.log("ADMIN_LOGIN_FAIL", "Failed login attempt for admin with username: " + username);
        }
    }

    private void adminMenu() {
        while(true) {
            System.out.println(Colors.CYAN + "\n=== Admin Panel ===" + Colors.RESET);
            System.out.println(Colors.YELLOW + "1. View Pending Applications");
            System.out.println("2. View Students by Branch");
            System.out.println("3. View Performance Reports");
            System.out.println("4. Manage Subjects");
            System.out.println("5. Log Out" + Colors.RESET);
            System.out.print("Enter your choice : ");
            try {
                String chInput = sc.nextLine();
                if (chInput.trim().equalsIgnoreCase("exit")) {
                    System.out.println(Colors.YELLOW + " Logging out from Admin Panel. Returning to Main Menu." + Colors.RESET);
                    Logger.log("ADMIN_LOGOUT", "Admin logged out.");
                    return;
                }
                int ch = Integer.parseInt(chInput);

                if (ch == 1) {
                    viewPendingApplications();
                } else if (ch == 2) {
                    searchStudentsByBranch();
                } else if (ch == 3) {
                    viewPerformanceReports();
                } else if (ch == 4) {
                    manageSubjects();
                } else if (ch == 5) {
                    System.out.println(Colors.YELLOW + " Logging out from Admin Panel. Returning to Main Menu." + Colors.RESET);
                    Logger.log("ADMIN_LOGOUT", "Admin logged out.");
                    return;
                } else {
                    System.out.println(Colors.RED + " Invalid choice!" + Colors.RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(Colors.RED + " Invalid input! Please enter a number." + Colors.RESET);
            }
        }
    }

    private void viewPendingApplications() {
        boolean hasPending = false;
        System.out.println(Colors.CYAN + "\n--- Pending Applications ---" + Colors.RESET);
        
        for (int i = 0; i < Register.users.size(); i++) {
            User user = Register.users.get(i);
            if (!user.isVerified() && !user.isRejected()) {
                hasPending = true;
                System.out.println(Colors.YELLOW + "\nApplication " + (i + 1) + " for: " + user.getName() + Colors.RESET);
                user.display();
                System.out.println(Colors.YELLOW + "\n1. Verify Application");
                System.out.println("2. Reject Application");
                System.out.println("3. Skip to Next" + Colors.RESET);
                System.out.print("Enter choice : ");
                
                try {
                    String chInput = sc.nextLine();
                    if (chInput.trim().equalsIgnoreCase("exit")) return;
                    int ch = Integer.parseInt(chInput);

                    if (ch == 1) {
                        user.setVerified(true);
                        user.addNotification("Your application has been verified. You can now log in to the portal.");
                        System.out.println(Colors.GREEN + " Application for " + user.getName() + " has been VERIFIED." + Colors.RESET);
                        Logger.log("APPROVAL", "Admin verified application for: " + user.getEmail());
                    } else if (ch == 2) {
                        user.setRejected(true);
                        user.addNotification("Your application has been rejected. For more information, please contact the admissions office.");
                        System.out.println(Colors.RED + " Application for " + user.getName() + " has been REJECTED." + Colors.RESET);
                        Logger.log("REJECTION", "Admin rejected application for: " + user.getEmail());
                    } else if (ch == 3) {
                        System.out.println(Colors.YELLOW + "Skipping " + user.getName() + "'s application." + Colors.RESET);
                    } else {
                        System.out.println(Colors.RED + " Invalid choice! Skipping this application." + Colors.RESET);
                    }
                } catch (NumberFormatException e) {
                    System.out.println(Colors.RED + " Invalid input! Skipping this application." + Colors.RESET);
                }
            }
        }

        if (!hasPending) {
            System.out.println(Colors.GREEN + " No pending applications at this time." + Colors.RESET);
        }
    }
    
    private void searchStudentsByBranch() {
        System.out.println(Colors.CYAN + "\n--- Search Students by Branch ---" + Colors.RESET);
        System.out.print("Enter branch name (e.g., CS, IT): ");
        String searchBranch = sc.nextLine();
        if (searchBranch.trim().equalsIgnoreCase("exit")) return;
        searchBranch = searchBranch.toUpperCase();

        boolean found = false;
        System.out.println(Colors.YELLOW + "\nSearching for students in " + searchBranch + " branch..." + Colors.RESET);
        for (User user : Register.users) {
            if (user.getBranch().equalsIgnoreCase(searchBranch)) {
                user.display();
                System.out.println(); // Add a newline for better readability between users
                found = true;
            }
        }

        if (!found) {
            System.out.println(Colors.RED + " No students found for the branch: " + searchBranch + Colors.RESET);
        }
    }

    private void viewPerformanceReports() {
        System.out.println(Colors.CYAN + "\n--- Performance Reports ---" + Colors.RESET);
        System.out.print("Enter branch name (e.g., CS, IT): ");
        String branch = sc.nextLine();
        if (branch.trim().equalsIgnoreCase("exit")) return;
        branch = branch.toUpperCase();

        int totalStudents = 0;
        int totalMathMarks = 0;
        int totalCsMarks = 0;
        int totalDsMarks = 0;
        int totalBeeMarks = 0;
        int totalAttendance = 0;

        for (User user : Register.users) {
            if (user.getBranch().equalsIgnoreCase(branch) && user.isVerified()) {
                totalStudents++;
                totalMathMarks += user.getMathMarks();
                totalCsMarks += user.getCsMarks();
                totalDsMarks += user.getDsMarks();
                totalBeeMarks += user.getBeeMarks();
                totalAttendance += user.getAttendance();
            }
        }

        if (totalStudents == 0) {
            System.out.println(Colors.RED + "No verified students found in branch: " + branch + Colors.RESET);
            return;
        }

        System.out.println(Colors.GREEN + "--- Report for Branch " + branch + " ---" + Colors.RESET);
        System.out.println("Total Verified Students: " + totalStudents);
        System.out.println("Average Math Marks: " + (double) totalMathMarks / totalStudents);
        System.out.println("Average CS Marks: " + (double) totalCsMarks / totalStudents);
        System.out.println("Average DS Marks: " + (double) totalDsMarks / totalStudents);
        System.out.println("Average BEE Marks: " + (double) totalBeeMarks / totalStudents);
        System.out.println("Average Attendance: " + (double) totalAttendance / totalStudents + "%");
        Logger.log("REPORT", "Admin viewed performance report for branch: " + branch);
    }

    private void manageSubjects() {
        System.out.println(Colors.CYAN + "\n--- Manage Subjects ---" + Colors.RESET);
        System.out.println(Colors.YELLOW + "1. Add a Subject");
        System.out.println("2. Remove a Subject");
        System.out.println("3. Back to Admin Panel" + Colors.RESET);
        System.out.print("Enter your choice: ");
        try {
            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 1) {
                addSubject();
            } else if (choice == 2) {
                removeSubject();
            } else if (choice == 3) {
                return;
            } else {
                System.out.println(Colors.RED + "Invalid choice." + Colors.RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(Colors.RED + "Invalid input. Please enter a number." + Colors.RESET);
        }
    }
    
    private void addSubject() {
        System.out.println(Colors.CYAN + "\n--- Add a New Subject ---" + Colors.RESET);
        System.out.print("Enter branch (CS/IT/ECE/MECH): ");
        String branch = sc.nextLine().toUpperCase();
        if (!branchCourses.containsKey(branch)) {
            System.out.println(Colors.RED + "Invalid branch. Cannot add subject." + Colors.RESET);
            return;
        }
        System.out.print("Enter Course Code (e.g., CS110): ");
        String code = sc.nextLine();
        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Credit Hours: ");
        int credits = Integer.parseInt(sc.nextLine());
        
        Course newCourse = new Course(code, name, credits);
        branchCourses.get(branch).add(newCourse);
        System.out.println(Colors.GREEN + "Successfully added " + name + " to " + branch + " branch." + Colors.RESET);
        Logger.log("SUBJECT_MANAGEMENT", "Admin added new subject " + code + " to " + branch);
    }
    
    private void removeSubject() {
        System.out.println(Colors.CYAN + "\n--- Remove a Subject ---" + Colors.RESET);
        System.out.print("Enter branch (CS/IT/ECE/MECH): ");
        String branch = sc.nextLine().toUpperCase();
        if (!branchCourses.containsKey(branch)) {
            System.out.println(Colors.RED + "Invalid branch." + Colors.RESET);
            return;
        }

        List<Course> courses = branchCourses.get(branch);
        System.out.println(Colors.YELLOW + "Available Subjects in " + branch + " branch:" + Colors.RESET);
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i));
        }

        System.out.print("Enter the number of the subject to remove: ");
        try {
            int choice = Integer.parseInt(sc.nextLine());
            if (choice > 0 && choice <= courses.size()) {
                Course removedCourse = courses.remove(choice - 1);
                System.out.println(Colors.GREEN + "Successfully removed " + removedCourse.getCourseName() + "." + Colors.RESET);
                Logger.log("SUBJECT_MANAGEMENT", "Admin removed subject " + removedCourse.getCourseCode() + " from " + branch);
            } else {
                System.out.println(Colors.RED + "Invalid subject number." + Colors.RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(Colors.RED + "Invalid input. Please enter a number." + Colors.RESET);
        }
    }
}