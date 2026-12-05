import java.util.Scanner;
public class in {
    public static void main(String[] args) {
        int n;
        Scanner ref = new Scanner(System.in);
        System.out.println("Enter value of n : ");
        n=ref.nextInt();
        in obj=new in();
        int result = obj.fact(n);
        System.out.print(result);
        ref.close();
        


        
    }
    int fact(int n){
       
        if(n==1){
            return 1;
        }else{
          return n * fact(n-1);
        }
        
    }
    
}
