
import java.util.Scanner;

public class Greatest {
    public static void main(String[] args) {
        int a,b,c,Max;
        System.out.print("Enter the values of a :");
        Scanner n = new Scanner(System.in);
        a=n.nextInt();
        System.out.print("Enter the values of b :");
        b=n.nextInt();
        System.out.print("Enter the values of c :");
        c=n.nextInt();
        Max = (a>b)?(a>c?a:c):(b>c? b:c);
            System.out.println("The Greatest from a,b and c is  : " + Max);
            n.close();

        

    }
}
