class Product {
    int id;
    String name;
    double price; 
    int quantity;
    Product(int id,String name,double price,int quantity){
        this.id=id;
        this.name=name;
        this.price=price;
        this.quantity=quantity;

    }
    void discounts(){
        double discounts=price*0.20;
        System.out.println("total bill="+(price-discounts));
    }
}
public class Task5 {
    public static void main(String[] args) {
        Product p=new Product(101, "pranay", 123234, 2);
        p.discounts();
        
    }
    
}
