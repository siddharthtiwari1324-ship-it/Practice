import java.util.Scanner;
public class Char {
    public static void main(String[] args) {
        char ch;
        System.out.print("Enter your Character : ");
        Scanner r = new Scanner (System.in);
        ch=r.next().charAt(0);//by default value 0
        System.out.println(ch);
        r.close();
    }
}
