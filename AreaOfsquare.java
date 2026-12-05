import java.util.Scanner;
public class AreaOfsquare {
    public static void main(String[] args) {
        double a, Area ;//a = side
        System.out.print("Enter a : ");
        Scanner obj = new Scanner (System.in);
        a = obj.nextDouble();
        Area = a * a;
        System.err.println("The Area Of Square is : " + Area);
        obj.close();


    }
}
