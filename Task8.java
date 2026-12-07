class  Patient{
   private int id;
    private String name;
   private int age;
   private String disease;
   private double fee;
   Patient(int id,String name, int age, String disease, double fee){
    this.id=id;
    this.name=name;
    this.age=age;
    this.disease=disease;
    this.fee=fee;

   }
   public void getId() {
System.out.println(id);
   }
   public void getName() {
    System.out.println(name);
   }
   public void getAge() {
    System.out.println(age);
   }
   public void getDisease() {
    System.out.println( disease);
   }
   public void getFee() {
   System.out.println( fee);
   }

    
}
public class Task8 {
    public static void main(String[] args) {
        Patient p=new Patient(101, "a", 21, "b", 852);
        p.getAge();
        p.getId();
        p.getDisease();
        p.getId();
        p.getName();
        
    }
    
}
