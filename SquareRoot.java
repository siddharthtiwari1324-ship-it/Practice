import java.util.Scanner;
public class SquareRoot {
    public static void main(String[] args) {
        int n;double i;
        System.out.print("Enter number : ");
        Scanner y = new Scanner (System.in);
        n=y.nextInt();
        i = Math.sqrt(n);
        System.out.print(i);
        y.close();

    }
}
