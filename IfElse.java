import java.util.Scanner;
public class IfElse {
    public static void main(String[] args) {
        int age;
        System.out.println("Enter your age");
        Scanner obj = new Scanner(System.in);
        age=obj.nextInt();
        if(age>=18){
            System.out.print("You are an Adult");
        }else{
            System.out.println("You are not an Adult");
        }
        obj.close();
      
    }
    
}
