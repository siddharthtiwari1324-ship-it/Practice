import java.util.Scanner;
public class AreaOfTriangle {
    public static void main(String[] args) {
      double a,b,c, Fraction =1.0/2.0,semiperimeter, Area;//a=base,b=height
      
      System.out.print("Enter base ,height and sides is : ");
      Scanner obj = new Scanner (System.in);
      a=obj.nextDouble();
      b=obj.nextDouble();
      c=obj.nextDouble();
      Area = Fraction*a*b ;
      semiperimeter = Fraction*(a+b+c);
      System.out.println("The Area of Triangle is : " + Area);
      System.out.println("The semiperimeter of Triangle is : " + semiperimeter);

      obj.close();


    }
}
