import java.util.Scanner;
public class AdditionofArray {
    public static void main(String[] args) {
     int a []=new int [5];
     int sum =0;
     Scanner obj = new Scanner(System.in);
     System.out.print("Enter element of array : ");
     for(int i =0;i<a.length;i++){
        a[i]=obj.nextInt();
     }
     System.out.print("Printed Array element : ");
     for (int i =0;i<a.length;i++){
        System.out.print(a[i]+" ");
     }
     for(int i =0;i<a.length;i++){
        sum=sum+a[i];
        
     }
     System.out.println("\nAddition "+sum);
         obj.close();
        }
}
