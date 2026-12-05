import java.util.Scanner;
public class Tribonacci {
    public static void main(String[] args) {
        int terms,a=0,b=1,c=1,d;
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter terms : ");
        terms=obj.nextInt();
        System.out.print("The Tribonacci series is : ");
        for(int i=1;i<=terms;i++)
            {
                System.out.print(a +" ");
                d=a+b+c;
                a=b;
                b=c;
                c=d;;

        }

     obj.close();
    }
}
