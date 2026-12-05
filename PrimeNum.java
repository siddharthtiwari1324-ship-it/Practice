import java.util.Scanner;
public class PrimeNum{
    public static void main(String[] args) {
        int n,count=0;
        System.out.print("Enter any number : ");
        Scanner ref = new Scanner (System.in);
        n=ref.nextInt();
        for(int i =1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
        System.out.println("Prime Number " + n);
        }else{
        System.out.println("Not a Prime Number " + n);

        }
        ref.close();

    }
}