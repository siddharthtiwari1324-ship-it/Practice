import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
         int a,i,sum=0;
         System.out.print("Give value for a : ");
         Scanner ab = new Scanner(System.in);
         a=ab.nextInt();
         
            if(a%2==0){
                for(i=0;i<=a;i=i+2){
                sum = sum+i;
                }
                System.out.println("Sum of Even number : "+ sum);

            }else{ for(i=1;i<=a;i=i+2){
                sum = sum + i;
            }
                
                System.out.println("Sum of Odd number :" + sum);
            }

            
         
         
         
         ab.close();

    }
}
