import java.util.Scanner;
public class demo{
    public static void main (String[]args){
        int size ,i;
        System.out.print("Enter the size of the Array : ");
        Scanner obj = new Scanner (System.in);
        size=obj.nextInt();
        int a[]=new int [size];
        for (i=0;i<size;i++){
            a[i]=obj.nextInt();
        }
        System.out.print("Printed Array Elements : ");
        for (i=0;i<size;i++){
      System.out.print(a[i] + " ");
        }
        obj.close();

    }
}