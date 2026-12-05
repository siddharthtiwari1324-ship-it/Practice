
import java.util.Scanner;
public class Add {
    public static void main(String[] args) {
        int a,b,sum;
        System.out.println("Enter thed value of two numbers : ");
        Scanner t=new Scanner (System.in);
        a=t.nextInt();
        b=t.nextInt();
        sum = a + b;
        System.out.println("Addition "  + sum);
        t.close();


    }
}
