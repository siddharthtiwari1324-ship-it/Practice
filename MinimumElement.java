import java.util.Scanner;
public class MinimumElement {
    public static void main(String[] args) {
        int a []=new int[5];int min;
        System.out.print("Enter element : ");
        Scanner obj =new Scanner (System.in);
        for(int i=0;i<a.length;i++)
            {
                a[i]=obj.nextInt();
        }
        min=a[0];
        for(int i=1;i<a.length;i++){
        if(a[i]<min)
            {
           min=a[i];
        }
     }
     System.out.print("The Minimum element is : " + min);
     obj.close();   
     }
}
