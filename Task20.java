class Payment{
    void processPayment() {
        System.out.println("processPayment");
    }
}
class UPIPayment extends  Payment{
    @Override 
     void processPayment() {
        System.out.println("Processing UPI Payment");
    }

}
class CardPayment extends  Payment{
    @Override 
    void processPayment() {
        System.out.println("Processing card Payment");
    }

}
class NetBankingPayment extends Payment{
     @Override 
    void processPayment() {
        System.out.println("Processing card Payment");
    }
    
}
public class Task20 {
    public static void main(String[] args) {
        NetBankingPayment ne=new NetBankingPayment();
        
    }
    
}
