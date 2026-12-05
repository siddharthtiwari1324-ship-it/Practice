public class BasicofMethod {
    public static void main(String[] args) {
     BasicofMethod r = new BasicofMethod();
       r.Disp();
       r.Add();
       r.Subtract();
    }
    void Disp(){
    System.out.println("Learn coding");
    }
    void Add(){
        int a=10,b=20;
        System.out.println("Sum = " + (a+b));
    }
    void Subtract (){
        int a= 65 , b=15;
        System.out.print("Subtraction = " + (a-b));
    }
}
