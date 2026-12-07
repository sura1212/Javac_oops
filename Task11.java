class DigitalWallet {
    private int userId;
    private String username;
    private double walletBalance;
    DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;
        this.walletBalance = walletBalance;
    }
    void addMoney(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else {
            walletBalance += amount;

            System.out.println("Money Added Successfully!");
            System.out.println("Added Amount: Rs." + amount);
            System.out.println("Wallet Balance: Rs." + walletBalance);
        }
    }
    void makePayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Payment Amount!");
        }
        else if (amount > walletBalance) {
            System.out.println("Insufficient Wallet Balance!");
        }
        else {
            walletBalance -= amount;

            System.out.println("Payment Successful!");
            System.out.println("Paid Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + walletBalance);
        }
    }
    void displayDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: Rs." + walletBalance);
    }
}

public class Task11 {
    public static void main(String[] args) {
         DigitalWallet wallet =new DigitalWallet(101, "Pranay", 1000);
        wallet.displayDetails();
        wallet.addMoney(500);
        wallet.makePayment(300);
        wallet.displayDetails();
        
    }
    
}
