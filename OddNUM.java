import java.util.Scanner;
public class OddNUM {
    public static void main(String[] args) {
        int a,n;
        System.out.print("Enter the value of a : ");
        Scanner obj=new Scanner (System.in);
        a=obj.nextInt();
        for (n=0;n<=a;n=n+2)
            System.out.print(n + " ");{

        }
        obj.close();

    }
}
