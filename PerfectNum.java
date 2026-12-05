import java.util.Scanner;
public class PerfectNum {
    public static void main(String[] args) {
        int n,sum=0;
        System.out.print("Enter number : ");
       Scanner obj=new Scanner (System.in);
       n=obj.nextInt();
       
       for(int i=1;i<n;i++){
        if(n%i==0){
            sum=sum+i;
        }
    }
        if(n==sum){
          System.out.println("Perfect Number " + sum);
        }else{
         System.out.println("Not a perfect number " + sum);
        }
       
       obj.close();
    }
}
