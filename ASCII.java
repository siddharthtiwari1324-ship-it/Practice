import java.util.Scanner;
public class ASCII {
    public static void main(String[] args) {
        char ch;
        System.out.print("Enter Your Charcter : ");
        Scanner r = new Scanner(System.in);
        ch=r.next().charAt(0);
        int a = ch ;
        System.out.println("The ASCII value of " + ch + " is " +a );
        r.close();
    }
}
