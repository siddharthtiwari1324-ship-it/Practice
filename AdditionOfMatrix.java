import java.util.Scanner;
public class AdditionOfMatrix {
    public static void main(String[] args) {
        int a[][]=new int[2][2];
        int b[][]=new int[2][2];
        int c[][]=new int[2][2];
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter data in first Matrix : ");
        for(int i =0;i<2;i++){
            for(int j=0;j<2;j++){
             a[i][j]=obj.nextInt();
            }
        }
        System.out.print("Enter data in second Matrix : ");
        for(int i =0;i<2;i++){
            for(int j=0;j<2;j++){
             b[i][j]=obj.nextInt();
            }
        }
         System.out.println("First Matrix : ");
        for(int i =0;i<2;i++){
            for(int j=0;j<2;j++){
             System.out.print(a[i][j] + " ");
            }
            System.out.println();

        }
         System.out.println("Second Matrix : ");
        for(int i =0;i<2;i++){
            for(int j=0;j<2;j++){
             System.out.print(b[i][j] + " ");
            }
                    System.out.println();
        }
        System.out.println("Addition Matrix : " );
        
        for(int i =0;i<2;i++){
            for(int j=0;j<2;j++){
            
             c[i][j]=a[i][j]+b[i][j];
             System.out.print(c[i][j] + " ");
            }
                    System.out.println();
        }
        obj.close();

    }
}
