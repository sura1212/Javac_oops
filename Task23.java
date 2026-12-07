
interface PaymentGateway {

    void makePayment(double amount);

    void refundPayment(double amount);
}

class UPI implements PaymentGateway {

    @Override
    public void makePayment(double amount) {
        System.out.println("UPI Payment Successful!");
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Payment Mode: UPI");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("UPI Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}


class CreditCard implements PaymentGateway {

    @Override
    public void makePayment(double amount) {
        System.out.println("Credit Card Payment Successful!");
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Payment Mode: Credit Card");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Credit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}


class DebitCard implements PaymentGateway {

    @Override
    public void makePayment(double amount) {
        System.out.println("Debit Card Payment Successful!");
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Payment Mode: Debit Card");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Debit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}


public class Task23 {

    public static void main(String[] args) {
        PaymentGateway payment;
        payment = new UPI();
        payment.makePayment(1000);
        payment.refundPayment(200);
        payment = new CreditCard();
        payment.makePayment(2000);
        payment.refundPayment(500);
        payment = new DebitCard();
        payment.makePayment(1500);
        payment.refundPayment(300);
    }
}

