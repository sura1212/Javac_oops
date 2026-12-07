class DeliveryEmployee{
    int id;
    String name;
    double salary;
    DeliveryEmployee(int id, String name, double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("id="+id);
        System.out.println("name="+name);
        System.out.println("salary="+salary);

    }
}
class FullTimeDeliveryEmployee extends  DeliveryEmployee{
    FullTimeDeliveryEmployee(int id, String name, double salary){
        super(id, name, salary);
    }
    void  display(){
        super.display();
    }
}
class PartTimeDeliveryEmployee extends  DeliveryEmployee{
    double salary=0;
    int workingHours =0;
    PartTimeDeliveryEmployee(int id, String name, double salary,int workingHours){
        super(id, name, salary);
        this.workingHours=workingHours;
      super.salary=0;
      this.salary=workingHours*300;

    }
    void display(){
        System.out.println("salary="+this.salary);
    }
}
public class Task16 {
    public static void main(String[] args) {
        FullTimeDeliveryEmployee f=new FullTimeDeliveryEmployee(10, "dfghjkl", 123456);
        f.display();
        
    }
    
}
