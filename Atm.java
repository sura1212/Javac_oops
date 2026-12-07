import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter the  account balance");
        double acb=sc.nextDouble();
       double withdrawa=0;
        double min=500;
        if(acb>min){
             System.out.println("enter the withdrawal amount");
            withdrawa =sc.nextDouble();
            System.out.println("the amount is withdrawal"+withdrawa);
            
            
        }
        else{
            System.out.println("no minimum balance");
        }
        System.out.println("total amount in the account="+(acb-withdrawa));
    }
    
}
