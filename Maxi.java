import java.util.Scanner;

public class Maxi {
    public static void main(String[] args) {
        int a,b,c,Max;
        System.out.println("Enter Three Numbers");
        Scanner obj = new Scanner (System.in);
        a=obj.nextInt();
        b=obj.nextInt();
        c=obj.nextInt();
        Max=(a>b)?(a>c?a:c):(b>c ? b:c);
        System.out.print("The Maaximum value is :" + Max);
        obj.close();

    }
}
