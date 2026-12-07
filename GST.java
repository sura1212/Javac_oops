import java.util.Scanner;

public class GST {
    public static void main(String[] args) {
        Scanner Sc=new  Scanner(System.in);
        System.out.println("enter the price of 5 iteam");
        double i1=Sc.nextDouble();
        double i2=Sc.nextDouble();
        double i3=Sc.nextDouble();
        double i4=Sc.nextDouble();
        double i5=Sc.nextDouble();
        double total=i1+i2+i3+i4+i5;
        double gst=total*0.18;
        total=total+gst;
        double bill=total;
        if(bill >=3000){
           double descont=bill*0.5;
           System.out.println(" final bill="+(bill-descont));


        }
        else{
            System.out.println("final bill="+bill);
        }
    }
    
}
