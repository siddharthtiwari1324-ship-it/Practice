import java.util.Scanner;
public class Pallindorme {
    public static void main(String[] args) {
        int a,r,s=0 ;
        Scanner ref = new Scanner (System.in);
        System.out.print("Enter any number : ");
        a=ref.nextInt();
        int c = a;
        while(a>0){
          r = a%10;
          s = s*10 + r;
          a=a/10;
        }
        if(c==s){
            System.out.println("Pallindrome number " + s);

          }else{
            System.out.println("Not a Pallindrome number " + s);
          }
        ref.close();
    
    }
}
