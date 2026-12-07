
class EmployeeAccount {

    private int employeeId;
    private String username;
    private String password;
    private String accessLevel;

    
    EmployeeAccount(int employeeId, String username,
                    String password, String accessLevel) {

        this.employeeId = employeeId;
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    void updatePassword(String oldPassword, String newPassword) {

        if (this.password.equals(oldPassword)) {

            if (newPassword != null && !newPassword.isEmpty()) {
                this.password = newPassword;
                System.out.println("Password Updated Successfully!");
            } else {
                System.out.println("New Password Cannot Be Empty!");
            }

        } else {
            System.out.println("Incorrect Old Password!");
        }
    }


    void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Username: " + username);
        System.out.println("Access Level: " + accessLevel);
        System.out.println("Password: ********");
    }
}
public class Task10 {
    public static void main(String[] args) {

        EmployeeAccount emp = new EmployeeAccount(101, "Pranay", "pass123", "Admin" );

       
        emp.displayDetails();

        emp.updatePassword("pass123", "newpass456");

        emp.displayDetails();
        
    }
    
}
