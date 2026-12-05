import java.util.Scanner;
public class Arnstrong {
    public static void main(String[] args) {
        int n,r,arm=0,c;
        System.out.print("Enter number : ");
        Scanner ref = new Scanner (System.in);
        n=ref.nextInt();
        c=n;
        while(n>0){
            r=n%10;
            arm=(r*r*r)+arm;
            n=n/10;
        }
        if(c==arm){
     System.out.print("Armstrong Number " + arm);
        }else{
            System.out.print(" Not an Armstrong Number " + arm);
        }
        ref.close();
    }
}
