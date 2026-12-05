import java.util.Scanner;
public class FactorialRecursion {
    public static void main(String[] args) {
 
        int b ;
        System.out.print("Enter any number : ");
       Scanner ref = new Scanner (System.in);
        b=ref.nextInt();

        FactorialRecursion obj = new FactorialRecursion ();
        int result =obj.fact(b);
       System.out.print("The Factorial of given number is  : " + result);
       ref.close();
    }
    int fact(int b){
        if(b==1){
            return 1;

        }
        else{
            return b * fact (b-1);
            
        }
        
    }
}
