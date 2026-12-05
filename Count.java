import java.util.Scanner;
public class Count {
    public static void main(String[] args) {
        int n,count=0;
        System.out.print("Enter n : ");
        Scanner r = new Scanner (System.in);
        n=r.nextInt();
        /*while(n>0){
            n=n/10;
           count++;
        }*/
       for(int i =n; i>0;i=i/10){
             count++;
       }
        System.out.println("The number of digits are : " + count);
        r.close();

    }
}
