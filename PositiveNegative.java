import java.util.Scanner;
public class PositiveNegative {
    public static void main(String[] args) {
     int n;
     System.err.print("Enter number : " );
     Scanner obj = new Scanner(System.in);
     n=obj.nextInt();
     if(n>0){
        System.out.println("Positive Number : " + n );
     
     }
     else if(n<0){
            System.out.println("Negitive Number : " + n );
     }
     else{
        System.out.println("Neither Positive and Negative Number : " + n );
     }
       obj.close();
    
    }
}
