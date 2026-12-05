import java.util.Scanner;
public class SearchArray {
    public static void main(String[] args) {
        int a[]=new int  [5];
        int n,count=0;
        Scanner obj= new Scanner (System.in);
        System.out.print("Enter Element in Array : ");
        for (int i=0;i<a.length;i++){
            a[i]=obj.nextInt();
        }
        System.out.print("Printed array element : "); 
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] + " ");
        }
        System.out.print("\nSearch element in array : ");
         n=obj.nextInt();

        for(int i = 0;i<a.length;i++){
            if(a[i]==n){
                count++;
            }
            }
                if(count>0){
                System.out.print("Elememt in Array Founded " + count +" " + "Times ");
            }else{
                System.out.print("Not Founded in Array : " + count);
            }
        
      obj.close();
    }
}
