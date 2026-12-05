import java.util.Scanner;
public class InsertArray {
    public static void main(String[] args) {
        int size;
        Scanner ref = new Scanner(System.in);
        System.out.print("Enter the size of an Array : ");
        size = ref.nextInt();
        int a[] = new int [size +1];
        System.out.print("Enter element in array : ");
        for (int i = 0 ;i<size ;i++){
          a[i] = ref.nextInt();
        }
       System.out.print("Enter location of an Array : ");
       int loc=ref.nextInt();
       System.out.print("Enter item : ");
       int item = ref.nextInt();
       for(int i=size ; i>loc;i--){
        a[i]=a[i-1];
       }
       a[loc]=item;
       size++;
       System.out.print("The new array is : ");
       for (int i = 0 ;i<size ;i++){
           System.out.print(a[i] + " ");
        }
      ref.close();
    }
}
 