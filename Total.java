import java.util.Scanner;
public class Total {
    public static void main(String[] args) {
        int a,b,c,d,e,sum;
        System.out.print("Enter the marks for all subject : ");
        Scanner y = new Scanner (System.in);
        a=y.nextInt();
        b=y.nextInt();
        c=y.nextInt();
        d=y.nextInt();
        e=y.nextInt();
        sum=a+b+c+d+e;
        System.out.println("Total Marks for all subject : " + sum);
        double avg = sum / 5.0;
        System.out.println("Average marks for all subject : " + avg);
        y.close();
    
    }
}
