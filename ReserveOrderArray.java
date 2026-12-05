import java.util.Scanner;
public class ReserveOrderArray{
    public static void main(String[] args){
        int arr []= new int[5];
        System.out.print("Enter element of Array : ");
        Scanner obj = new Scanner (System.in);
        for(int i =0;i<arr.length;i++){
            arr [i]=obj.nextInt();
        }
        System.out.print("Printed Array Element :");
        for(int i =0;i<arr.length;i++){
         System.out.print(arr[i] + " ");
    }
    System.out.print("\nReverse Array Element : ");
    for(int i=arr.length-1;i>=0;i--){
            
         System.out.print(arr[i]+" " );
}
obj.close();
    }
}