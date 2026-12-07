class Calculator{
    void add(int a,int b){
        System.out.println(a+b);
    }
    void add(int a,int b, int c){
        System.out.println(a+b+c);
    }
    void add(double a, double b){
        System.out.println(a+b);
    }
    void muti(int a, int b){
        System.out.println(a*b);
    }
    void muti(int a, int b,int c){
        System.out.println(a*b*c);
    }
    void muti(double a, double b){
        System.out.println(a*b);
    }
}
public class Task17 {
    public static void main(String[] args) {
        Calculator  c=new  Calculator();
        c.add(1, 2);
        c.muti(1, 2);
        
        
    }
    
}
