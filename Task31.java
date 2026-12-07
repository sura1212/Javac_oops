
import java.util.ArrayList;

class Employee {

    private int employeeId;
    private String name;
    private String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}


class Project {

    private String projectName;
    private int duration;
    private String status;

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    public String getProjectName() {
        return projectName;
    }

    public void displayProject() {
        System.out.println("Project Name: " + projectName);
        System.out.println("Duration: " + duration + " Months");
        System.out.println("Status: " + status);
    }
}

class Team {

    private ArrayList<Employee> members = new ArrayList<>();

    
    void addEmployee(Employee emp) {

        for (Employee e : members) {

            if (e.getEmployeeId() == emp.getEmployeeId()) {
                System.out.println("Employee Already Allocated!");
                return;
            }
        }

        members.add(emp);
        System.out.println(emp.getName() + " Allocated Successfully!");
    }

    void displayTeam() {

        System.out.println("\n----- Team Members -----");

        for (Employee e : members) {
            System.out.println("ID: " + e.getEmployeeId()
                    + ", Name: " + e.getName());
        }
    }
}

class ProjectManager extends Employee {

    private Project project;
    private Team team;

    ProjectManager(int id, String name, String department,
                   Project project) {

        super(id, name, department);
        this.project = project;
        this.team = new Team();
    }

  
    void assignEmployee(Employee emp) {
        team.addEmployee(emp);
    }
    void displayReport() {

        System.out.println("\n===== PROJECT ALLOCATION REPORT =====");

        System.out.println("\nProject Manager Details:");
        displayEmployee();

        System.out.println("\nProject Details:");
        project.displayProject();

        team.displayTeam();

        System.out.println("\n===== REPORT COMPLETED =====");
    }
}


public class Task31 {

    public static void main(String[] args) {

        Project p1 = new Project( "Online Shopping System", 6, "In Progress");

        ProjectManager manager = new ProjectManager( 101, "Rahul", "IT", p1 );

        Employee e1 = new Employee( 102, "Pranay", "Development");

        Employee e2 = new Employee( 103, "Arun", "Testing"  );

        Employee e3 = new Employee( 104, "Priya", "Database" );

        // Assign employees
        manager.assignEmployee(e1);
        manager.assignEmployee(e2);
        manager.assignEmployee(e3);

        // Duplicate allocation
        manager.assignEmployee(e1);

        // Display report
        manager.displayReport();
    }
}
