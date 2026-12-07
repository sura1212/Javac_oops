class Vehicle{
    int num;
    String brand;
    String model;
    Vehicle(int num,String brand,String price){
        this.num=num;
        this.brand=brand;
        this.model=price;

    }
    void display(){
        System.out.println("num="+num);
        System.out.println("brand="+brand);
        System.out.println("model="+model);
    }
}
class car extends  Vehicle{
      int seats;

    car(int id, String brand, String model, int seats) {
        super(id, brand, model);
        this.seats = seats;
    }
    void display(){
        super.display();
        System.out.println("seats"+seats);
    }
}
public class Task13 {
    public static void main(String[] args) {
           car car = new car(101, "Toyota", "Innova", 7);
           car.display();
    }
    
}
