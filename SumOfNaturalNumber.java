import java.util.Scanner;
public class SumOfNaturalNumber {
    public static void main(String[] args) {
        int n,i ,sum=0;
        System.out.print("Enter the valur of n : ");
        Scanner obj = new Scanner (System.in);
        n=obj.nextInt();
        for( i=1;i<=n;++i){
            sum = sum+i;
        }
        System.out.println(sum);
        obj.close();


    }
}
