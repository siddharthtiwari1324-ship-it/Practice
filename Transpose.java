import java.util.Scanner;
public class Transpose {
    public static void main(String[] args) {
      int a[][]=new int [2][2];
      Scanner obj = new Scanner (System.in);
      System.out.print("Enter element in matrix : ");
      for (int i =0;i<2;i++){
        for(int j =0;j<2;j++){
       a[i][j]=obj.nextInt();
        }
        System.out.println();
      }
      System.out.println("Matrix ");
      for (int i =0;i<2;i++){
        for(int j =0;j<2;j++){
       System.out.print(a[i][j] + " ");
        }
        System.out.println();
      }
System.out.println("Transpose matrix ");
      for (int i =0;i<2;i++){
        for(int j =0;j<2;j++){
      System.out.print(a[j][i] + " ");
        }
        System.out.println();
      }
      obj.close();

    }
}
