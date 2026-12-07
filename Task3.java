import java.util.Scanner;

class Student{
    Scanner sc=new Scanner(System.in);
    void display(){
        System.out.println("enter the date");
        int id=sc.nextInt();
        String name=sc.next();
        String dep=sc.next();
        System.out.println("enter the marks");
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        int total=m1+m2+m3;
        System.out.println("total="+total);
        double per=(total/300)*100;
        if(per <=35){
            System.out.println("pass");
        }
        else{
            System.out.println("failer");
        }

    }

}
public class Task3 {
    public static void main(String[] args) {
        Student s =new Student();
        s.display();
        
    }
    
}
