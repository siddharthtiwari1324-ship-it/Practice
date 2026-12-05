import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        
    
    int n,a;
    
    Scanner r =new Scanner(System.in);
    n=r.nextInt();
    System.out.print("Enter n: ");
    for(a=1;a<=10;a++){
        System.out.println(n+"*"+a+"="+n*a);
    }
        
    r.close();
 }
}