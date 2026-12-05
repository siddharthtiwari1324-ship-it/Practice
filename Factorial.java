
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        int n,fact=1;
        System.out.print("Enter n : ");
        Scanner y=new Scanner(System.in);
        n=y.nextInt();
        for(int i=1;i<=n;i++){
         fact=fact*i;
        }
        System.out.print("The Factorial of n is : " + fact);
        y.close();
    }
}
