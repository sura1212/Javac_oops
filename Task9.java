
class MobileRecharge {

    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;
    private double balance = 0;

    MobileRecharge(String mobileNumber, String operator) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
    }

    boolean validateMobile() {
        return mobileNumber.matches("[6-9][0-9]{9}");
    }

    void recharge(double amount, int days) {

        if (!validateMobile()) {
            System.out.println("Invalid Mobile Number!");
            return;
        }

        if (amount <= 0 || days <= 0) {
            System.out.println("Invalid Recharge Amount or Validity!");
            return;
        }

        rechargeAmount = amount;
        validity = days;

        balance += amount;

        System.out.println("Recharge Successful!");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Recharge Amount: Rs." + rechargeAmount);
        System.out.println("Validity: " + validity + " Days");
        System.out.println("Current Balance: Rs." + balance);
    }

    void displayBalance() {
        System.out.println("Recharge Balance: Rs." + balance);
    }
}
public class Task9 {
    public static void main(String[] args) {
         MobileRecharge m = new MobileRecharge("9876543210", "Jio");

        m.recharge(299, 28);

        m.displayBalance();
    }
    
}
