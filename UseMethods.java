import java.util.Scanner;

public class UseMethods {
    int a,b;
    int sum,sub,multi,div,rem;
    
    public static void main(String[] args) {
        UseMethods obj =  new UseMethods();
        obj.Fun();
        obj.Process();
        obj.Output();
    }
    void Fun(){
        Scanner obj  = new Scanner(System.in);
        System.out.println("Enter two numbers : ");

        a=obj.nextInt(); 
        b=obj.nextInt(); 
        obj.close();
    }
    void Process(){
        sum=a+b;
        sub=a-b;
        multi=a*b;
        div=a/b;
        rem=a%b;

    }
    void Output(){
        System.out.println("Sum = " + sum);
        System.out.println("Subtract = " + sub);
        System.out.println("Multiplication = " + multi);
        System.out.println("Division = " + div);
        System.out.println("Modulus = " + rem);

                                
    }
   
}
