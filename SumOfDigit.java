import java.util.Scanner;
public class SumOfDigit {
    public static void main(String[] args) {
        int i,n, sum =0;
        System.out.print("Enter n : ");
        Scanner inner = new Scanner (System.in);
        n=inner.nextInt();
        while(n>0){
            i=n%10;
           sum = sum + i;
            n=n/10;
            
        }
        System.out.println("THE SUM OF DIGITS ARE : " + sum);
        inner.close();
    }
}
