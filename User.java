import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private String number;
    private String password;
    private int age;
    private String address;
    private String gender;
    private String branch;
    private int mathMarks;
    private int csMarks;
    private int dsMarks;
    private int beeMarks;
    private int attendance;
    private double balance;
    private boolean isVerified;
    private boolean isRejected;
    private List<String> notifications;
    private List<Course> registeredCourses;

    public User(String name, String email, String number, String password, int age, String address, String gender, String branch) {
        this.name = name;
        this.email = email;
        this.number = number;
        this.password = password;
        this.age = age;
        this.address = address;
        this.gender = gender;
        this.branch = branch;
        this.isVerified = false;
        this.isRejected = false;
        this.mathMarks = 0;
        this.csMarks = 0;
        this.dsMarks = 0;
        this.beeMarks = 0;
        this.attendance = 0;
        this.balance = 1000.0; // Initial fee balance
        this.notifications = new ArrayList<>();
        this.registeredCourses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getNumber() {
        return number;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAge() {
        return age;
    }
    
    public String getAddress() {
        return address;
    }
    
    public String getGender() {
        return gender;
    }

    public String getBranch() {
        return branch;
    }

    public int getMathMarks() {
        return mathMarks;
    }

    public void setMathMarks(int mathMarks) {
        this.mathMarks = mathMarks;
    }

    public int getCsMarks() {
        return csMarks;
    }

    public void setCsMarks(int csMarks) {
        this.csMarks = csMarks;
    }

    public int getDsMarks() {
        return dsMarks;
    }

    public void setDsMarks(int dsMarks) {
        this.dsMarks = dsMarks;
    }

    public int getBeeMarks() {
        return beeMarks;
    }

    public void setBeeMarks(int beeMarks) {
        this.beeMarks = beeMarks;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    public boolean isRejected() {
        return isRejected;
    }

    public void setRejected(boolean rejected) {
        isRejected = rejected;
    }
    
    public List<String> getNotifications() {
        return notifications;
    }

    public void addNotification(String notification) {
        this.notifications.add(notification);
    }
    
    public List<Course> getRegisteredCourses() {
        return registeredCourses;
    }

    public void registerCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            registeredCourses.add(course);
        }
    }
    
    public void removeCourse(Course course) {
        registeredCourses.remove(course);
    }

    public void display() {
        System.out.println(Colors.BLUE + "--- User Details ---" + Colors.RESET);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Mobile Number: " + number);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Gender: " + gender);
        System.out.println("Branch: " + branch);
        System.out.println("Verification Status: " + (isVerified ? Colors.GREEN + "Verified" + Colors.RESET : Colors.RED + "Pending" + Colors.RESET));
        if (isRejected) {
            System.out.println("Rejection Status: " + Colors.RED + "Rejected" + Colors.RESET);
        }
    }
}