import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
        int terms,a=0,b=1,c;
       Scanner ref=new Scanner(System.in);
       System.out.print("Enter terms : "); 
       terms=ref.nextInt();
        System.out.print("The Fionacci series is : ");
       for(int i=1;i<=terms;i++){
        System.out.print(a +" ");
        c=a+b;
        a=b;
        b=c;
        
       }
       ref.close();
    }
}
