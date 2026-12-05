import java.util.Scanner;
public class delteteArray {
    public static void main(String[] args) {
        Scanner ref = new Scanner(System.in);
        System.out.print("Enter size of an array : ");
        int size = ref.nextInt();
       
        int a[]=new int [size];
        System.out.print("Enter the element in an array : ");
        for(int i=0;i<size;i++){
            a[i]=ref.nextInt();
        }
        System.out.print("Enter location : ");
        int loc = ref.nextInt();
        for(int i=loc;i<size-1;i++){
         a[i]=a[i+1];
        }
        size--;
     System.out.print("The array after deletion is : ");
     for(int i=0;i<size;i++){
            System.out.print(a[i] + " ");
                 }
                   ref.close(); 
    }
}