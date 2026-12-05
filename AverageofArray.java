import java.util.Scanner;
public class AverageofArray{
    public static void main(String[] args) {
        int size;
        int sum=0;
        System.out.print("Enter the size of an array : ");
        Scanner ref = new Scanner(System.in);
        size = ref.nextInt();
        int a[]=new int [size];
        System.out.print("Enter the element in the array : ");
        for(int i=0;i<a.length;i++){
           a[i]=ref.nextInt();
        }
      
       for(int i=0;i<a.length;i++){
        sum=sum+a[i];
       }
        System.out.print("The sum of the element in Array :" + sum);
        double avg = sum/a.length;
         System.out.print("\nThe avg of the element in Array :" + avg);

        ref.close();

    }
}