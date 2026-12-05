import java.util.Scanner;
public class newKeyword {
    public static void main(String[]args ){
    int size;
    System.out.print("Enter size of an array : ");
    Scanner scanner = new Scanner(System.in);
    size= scanner.nextInt();
    int a[] = new int [size];
     System.out.print("Enter element of an array : ");
     for(int i=0;i<size;i++){
        a[i]=scanner.nextInt();
     }
      System.out.print("Printed element of an array : ");
       for(int b : a)
     {
     System.out.print(b + " ");
    }
    scanner.close();
    }
}
