import java.util.Scanner;
public class DivisibleBy5 {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter value  : ");
        Scanner obj = new Scanner(System.in);
        n= obj.nextInt();
        if (n%5==0){
            System.out.println("Divisible by 5 :" + n);//100/5=20 (Quotient);100%5==0
        }
      else {
        System.out.println(" Not Divisible by 5 :" + n);
      }
      obj.close();
    }
}
