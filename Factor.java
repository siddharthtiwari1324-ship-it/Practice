import java.util.Scanner;
public class Factor {
    public static void main(String[] args) {
        int  n ;
        System.out.print("Enter the number : ");
        Scanner obj = new Scanner (System.in);
        n=obj.nextInt();
        for (int i =1;i<=n;i++ ){
            if(n%i==0){
         System.out.println(i);
            }
            obj.close();
        }

        
        
        
            
        }
        
        }
        

