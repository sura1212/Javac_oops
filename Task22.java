import java.util.Scanner;

abstract class  Attendance {
    abstract void  calculateWorkingHours();
    void displayAttendance(){
        System.out.println("attrndance");
    }
}
class OfficeAttendance extends  Attendance{
    
    public  void  calculateWorkingHours(){
        System.out.println("working hours="+40);
    }
    @Override
    void displayAttendance() {
        
        super.displayAttendance();
    }
}
class RemoteAttendance extends  Attendance{
     public  void  calculateWorkingHours(){
        System.out.println("working hours="+40);
    }
    void displayAttendance(){
        super.displayAttendance();
    }
}
public class Task22 {
    public static void main(String[] args) {
        RemoteAttendance r=new RemoteAttendance();
        
    }
    
}
