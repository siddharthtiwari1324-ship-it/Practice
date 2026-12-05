import java.util.Scanner;
public class Reverse {
    public static void main(String[] args) {
        int n,i;
        System.out.print("Enter any number : ");
        Scanner red = new Scanner (System.in);
        n=red.nextInt();
     while( n>0){
        i=n%10;
     System.out.print(i);
     n=n/10;
     }

        red.close();

    }
}
