import  java.util.Scanner;
public class Ascending {
    public static void main(String[] args) {
        int size,i,j,temp;
        System.out.print("Enter the size of an array : ");
        Scanner obj = new Scanner(System.in);
        
        size=obj.nextInt();
        int a[]=new int[size];
        System.out.print("Enter the element in an array : ");
        for(i=0;i<a.length;i++){
            a[i]=obj.nextInt();
        }
        for(i=0;i<a.length;i++)
            {
            for(j=i+1;j<a.length;j++)
                {
               
                if(a[i]>a[j]){
                 temp=a[i];
                 a[i]=a[j];
                 a[j]=temp;

                }

            }
        }
        System.out.print("TheAscending order of an array is : ");
        for(i=0;i<a.length;i++){
          System.out.print(a[i] + " ");
        }
         
     
     obj.close();
    }
}
