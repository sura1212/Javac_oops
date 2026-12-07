import java.util.Scanner;

public class AttendanceSalary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of days in a montly");
        int day=sc.nextInt();
        System.out.println("enter the no of lives in montly");
        int lives=sc.nextInt();
        int workingday=day-lives;
        System.out.println("workingday in montly="+workingday);
        System.out.println("enter the salary per day ");
        double salaryDay=sc.nextDouble();
        System.out.println("salary for montly="+(workingday*salaryDay));
    }
    
}
