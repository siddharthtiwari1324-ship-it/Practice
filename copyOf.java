import java.util.Scanner;
import java.util.Arrays;
public class copyOf {
    public static void main(String[] args) {
        int a []=new int[5];
        Scanner ref = new Scanner(System.in);
        System.out.print("Enter size : ");
        for (int i=0;i<a.length;i++)
            {
        a[i]=ref.nextInt();
        }
       int a2 []=Arrays.copyOf(a,6);
       a2[5]=200;
       System.out.print("Enter data in array a2 : ");
       for(int i=0;i<a2.length;i++){
        System.out.print( a2[i]+" ");
       }
     ref.close();
    }
}
