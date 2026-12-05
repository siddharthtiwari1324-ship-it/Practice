import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        int a;
        System.out.print("Enter the value of a : ");
        Scanner t = new Scanner (System.in);
        a=t.nextInt();
        if(a%2==0){
            System.out.println("Even Number");

        }else{
            System.out.println("Odd Number");
        }
        t.close();
    }
}
