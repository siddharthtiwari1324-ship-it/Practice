import java.util.Scanner;

public class Switch {
    public static void main(String [] args) {
        int a,b,ch;
        System.out.print("Enter values : ");
        Scanner r=new Scanner (System.in);
        a=r.nextInt();
        b=r.nextInt();
        System.out.print("Enter your choice :  ");
        ch=r.nextInt();
        switch (ch)
         {

             case 1: System.out.println("Sum"+ " " + (a+b));
            break;
             case 2:System.out.println("Subtraction" +" "+ (a-b));
            break;
             case 3:System.out.println("Multiplication"+ " " + (a*b));
            break;
             case 4:System.out.println("Division"+" " + (a/b));
            break;
            default:System.out.println("Invaild Error");
            

        }
        System.out.println("Welcome to Coding World");

        r.close();
    }
}
