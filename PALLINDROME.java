import java.util.Scanner;
public class PALLINDROME{
    public static void main(String[] args) {
        int n,r ,s=0,c;
        System.out.print("Enter number ");
        Scanner ref = new Scanner (System.in);
   
      n=ref.nextInt();
      c=n;
      while(n>0){
      r=n%10;
      s=s*10+r;
      n=n/10;
      }
      if (c==s){
       System.out.println("PALLINDROME NUMBER "  );
      }else{
      System.out.println("NOT A PALLINDROME NUMBER");
      }

        ref.close();
    }

    }
