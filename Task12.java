class Employee {
    int id;
    String name;
    String dep;
    Employee(int id, String name, String dep){
        this.id=id;
        this.name=name;
        this.dep=dep;
    }
    void display(){
        System.out.println("id="+id);
        System.out.println("name="+name);
        System.out.println("dep"+dep);
    }
}
class TeachingStaff  extends Employee{
     String subject;
    int teachingHours;

    TeachingStaff(int id, String name, String department, String subject, int teachingHours) {

        super(id, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    } 
    void display(){
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: Rs." + teachingHours*500);

    }

}
class NonTeachingStaff extends Employee {

    String jobRole;
    int workingHours;

    NonTeachingStaff(int id, String name, String department,String jobRole, int workingHours) {

        super(id, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: Rs." + workingHours*300);
    }
}
public class Task12 {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(101, "Rahul", "Computer Science","Java", 40);
        t.display();
    
}
    
}
