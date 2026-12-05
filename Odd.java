import java.util.Scanner;
public class Odd {
    public static void main(String[] args) {
        int a,n;
        System.out.print("Enter the number of a : ");
        Scanner o = new Scanner (System.in);
        a=o.nextInt();
        for (n=1;n<=a;n=n+2){
            System.out.println(n+"");
        }
        o.close();
    }
}
