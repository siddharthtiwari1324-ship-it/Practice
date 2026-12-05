import java.util.Scanner;
public class AreaOfCircle{
   public static void main (String [] args){
    final double PI = 3.14;
     double r,Area;
     System.out.print("Enter radius : ");
     Scanner obj = new Scanner (System.in);
     r=obj.nextDouble();

     Area = PI *r *r;
     System.out.println("The area of Circle is :  " + Area);
     obj.close();


   }
}
