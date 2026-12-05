import java.util.Scanner;
public class Matrixin2DArray {
    public static void main(String[] args) {
        int a[][]=new int[2][2];
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter element in array : ");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
            a[i][j]=obj.nextInt();
            }
        }
        System.out.print("The matrix is : \n");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
            System.out.print(a[i][j] +" ");
            }
            System.out.println();
        }
        obj.close();
    }
    
}
