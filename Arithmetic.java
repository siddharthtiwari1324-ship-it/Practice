/*import java.util.Scanner;

public class Arithmetic {
    public static void main (String [] args) {
        int a,b;
        System.out.println("Enter two numbers...");
        Scanner r = new Scanner (System.in);
        a=r.nextInt();
        b=r.nextInt();
        System.out.println("Addition " + (a+b));
        System.out.println("Subtraction " + (a-b));
        System.out.println("Multiplication " + (a*b));
        System.out.println("Division " + (a/b));
        System.out.println("Modulus " + (a%b));


    
    }
    
}+*/
import java.util.Scanner;
 public class Arithmetic {
    public static void main (String [] args) {
        int a ,b;
        System.out.println("Enter two numbers...");
    Scanner r = new  Scanner (System.in);
    a=r.nextInt();
    b=r.nextInt();
    

    
        
  
        System.out.println("Addition " + (a+b));
        System.out.println("Subtraction " + (a-b));
        System.out.println("Multiplication " + (a*b));
        System.out.println("Division " + (a/b));
        System.out.println("Modulus " + (a%b));
        r.close();
    }
}