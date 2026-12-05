import java.util.Scanner;
import java.util.Arrays;
public class Sort {
    public static void main(String[] args) {
        int a[]=new int [5];
        Scanner obj = new Scanner (System.in);
        System.out.print("Enter element : ");
        for(int i=0;i<a.length;i++){
           a[i]=obj.nextInt();
        }
        Arrays.sort(a);
       for(int i=0;i<a.length;i++){
          System.out.print(a[i] + " ");
        }
        obj.close();
    }
}
