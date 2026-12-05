import java.util.Scanner;
public class SwapWithoutThirdVariable {
    public static void main(String[] args) {
        int a,b;//a=100;b=200
        System.out.print("Enter two numbers : ");
        Scanner obj = new Scanner (System.in);
        a=obj.nextInt();
        b=obj.nextInt();
        System.out.println("Before Swapping : " + a + " "+ b);
        a=a+b;//100+200=300
        b=a-b;//300-200=100
        a=a-b;//300-100=200
        System.out.println("After Swapping : " + a + " "+ b);
        obj.close();
    }
}
