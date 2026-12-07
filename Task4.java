import java.util.Scanner;

class Employee{
    Scanner sc=new Scanner(System.in);
    void display(){
        System.out.println("enter the id");
    int id=sc.nextInt();
    System.out.println("enter the name");
    String name=sc.next();
    System.out.println("enter the salary");
    double salary=sc.nextDouble();
    System.out.println("enter the dep");
    String dep=sc.next();
    double hra=salary*0.10;
    System.out.println("hra="+hra);
    double da=salary*0.2;
    System.out.println("da="+da);
    double gross=salary-hra-da;
    System.out.println("gross salary="+gross);
    double netSalary=salary+hra+da;
    System.out.println("netSalary="+netSalary);

    }
}
public class Task4 {
    public static void main(String[] args) {
        Employee e=new  Employee();
        e.display();
        
    }
    
}
