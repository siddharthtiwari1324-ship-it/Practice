
import java.util.Scanner;
class M {
      
    public static void main (String [] args){
        int n;
        System.out.print("Enter the value of n : ");
        Scanner no = new Scanner (System.in);
        n=no.nextInt();
        for( int i=1;i<=n;i++){
            System.out.println(i);

        }
        no.close();

    }

}

