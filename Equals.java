import java.util.Scanner;
import java.util.Arrays;
public class Equals {
    public static void main(String[] args) {
        int a[]=new int [5];
        int a2[]=new int[5];
        Scanner ref = new Scanner(System.in);
        System.out.print("Enter element : ");
        for(int i = 0;i<a.length;i++){
       a[i]=ref.nextInt();
        }
        System.out.print("Enter data in array 2 : ");
        for(int i = 0;i<a.length;i++){
       a2[i]=ref.nextInt();
        }

        boolean b= Arrays.equals(a,a2);
     
       System.out.print("Is both array are same : " + b);
        
        ref.close();
    }
}
