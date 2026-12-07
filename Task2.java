class BankAccount {
    String name;
    String number;
    double  balance;
    double deposit;
    double total;
    BankAccount(String name,String number,double balance){
        this.name=name;
        this.number=number;
        this.balance=balance;
    }
    public  void deposit(double deposit){
        deposit=deposit;
        System.out.println("deposit"+deposit);

    }
    public  void withdraw(double withdraw){
        total=balance+deposit-withdraw;
      

    }
    public  void displayBalance(){
        System.out.println("balance="+total);
    }

}
public class Task2 {
    public static void main(String[] args) {
        BankAccount b=new  BankAccount("pranay","74185296" , 445555.22);
        b.deposit(9000);
        b.withdraw(500);
        b.displayBalance();

        
    }
    
}
