import java.util.Scanner;
public class CopyArray {
    public static void main(String[] args) {
        int a []= new int [5];
        int b []= new int [5];
        
        Scanner obj = new Scanner (System.in);
        System.out.print("Enter element in array : ");
        for(int i=0;i<a.length;i++){
            a[i]=obj.nextInt();
        }
        System.out.print("Elements of First Array : ");
         for(int i=0;i<a.length;i++){
        System.out.print(a[i]+ " ");
    }
    System.out.print("\nElement of Second Array : ");
     for(int i=0;i<a.length;i++){
           b[i]=a[i];
            System.out.print(b[i] +" ");
        }
        
        obj.close();
}
}