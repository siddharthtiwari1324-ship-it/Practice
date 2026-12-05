import java.util.Scanner;
public class Calculator {
    public static void main(String[]args){
        int a =6,b=12,ch;
        System.out.println("Enter Your Choice !");
        Scanner y=new Scanner(System.in);
        ch=y.nextInt();
        switch(ch){
            case 1: System.out.println("Sum " + " " +(a+b));
            break;
            case 2: System.out.println("Subtraction " + " " +(b-a));
            break;
            case 3: System.out.println("Multiplication " + " " +(b*a));
            break;
            case 4: System.out.println("Division " + " " +(b/a));
            break;
            default:System.out.println("Dealing with this stuff");
        }
       y.close();
    }
}
