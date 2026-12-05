import java.util.Scanner;
public class LengthOfAnArray {
    public static void main(String[] args) {
        int a []=new int[4];
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the element of an array : ");
        for (int i=0;i<a.length;i++){
            a[i]=obj.nextInt();
        }
        System.out.print("Printed Array : ");
        for(int i = 0 ;i<a.length;i++){
            System.out.print(a[i] + " ");
        }
        System.out.print("\nLength of an array : "  +a.length);
        obj.close();

    }
}
