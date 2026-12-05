import java.util.Scanner;
public class AreaOfRectangle {
    public static void main(String[] args) {
        double l,b,Area;
        System.out.print("Enter length and breadth : ");
        Scanner obj = new Scanner(System.in);
        l=obj.nextDouble();
        b=obj.nextDouble();
        Area = l*b;
        System.out.println("Area of Rectangle is : " + Area);
        obj.close();

    }
}
