import java.util.Scanner;
public class MaxNum {
    public static void main(String[] args) {
        int a,b,max;
        System.out.println("Enter the values");
        Scanner r = new Scanner (System.in);
        a=r.nextInt();
        b=r.nextInt();
     max = (a>b? a : b);
     System.out.println("The Maximum value is " + max);
        r.close();

    }
}
