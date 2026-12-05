import java.util.Scanner;
public class MirrorMatrix {
    public static void main(String[] args) {
        int a [][] = new int [2][2];
        Scanner ref = new Scanner (System.in);
        System.out.println("Enter Element in the matrix : ");
        for(int i =0;i<2;i++){
            for(int j= 0; j<2;j++){
            a[i][j]=ref.nextInt();
            }
            System.out.println();
        }

       System.out.println("Matrix : ");
        for(int i =0;i<=1;i++){
            for(int j= 0; j<=1;j++){
            System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
         

        System.out.println("Mirror Matrix : ");
        for(int i =0;i<=1;i++){
            for(int j=1; j>=0;j--){
            System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        ref.close();
    }
}
