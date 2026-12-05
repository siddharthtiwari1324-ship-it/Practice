import java.util.Scanner;

public class calcultor {
    public static void main(String[] args) {
        int a,b,ch;//ch=choice
        System.out.println("Enter a and b : ");
        Scanner obj=new Scanner (System.in);
        a=obj.nextInt();
        b=obj.nextInt();
        System.out.println("Enter choice : ");
        ch=obj.nextInt();
        switch(ch){
            case 1:System.out.println("Addition: " + (a+b));
            break;
            case 2:System.out.println("Subtraction: " + (a-b));
            break;
            case 3:System.out.println("Multiplication: " + (a*b));
            break;
            case 4:System.out.println("Division: " + (a/b));
            break;
            default:System.out.println("Unavailable to find");
            break;
        }

        obj.close();
    }
}
