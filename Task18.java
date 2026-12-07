class  EmployeeBonus{
    public void  calculateBonus(){
        System.out.println("calculateBonus");
    }
    public  void calculateBonus(double salary, String  performance){
        System.out.println(salary);
        System.out.println( performance);

    }
    public  void calculateBonus(double salary, int year){
        System.out.println(salary + year);

    }
    public  void calculateBonus(double salary, String  performance,int year){
        System.out.println(salary);
        System.out.println( performance);
        System.out.println(year);

    }
}
public class Task18 {
    public static void main(String[] args) {
        EmployeeBonus e=new EmployeeBonus();
        e.calculateBonus();
        e.calculateBonus(200000, 990);
        
    }
    
}
