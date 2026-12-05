import java.util.Scanner;
public class NestedIf {
    public static void main(String[] args) {
        int age;
        System.out.println("Enter your age");
        Scanner obj=new Scanner(System.in);
        age=obj.nextInt();
        if(age<=50)
            if(age<=10 ){
                System.out.println("He is child.");

            }
            else{ if (age>10 && age <=50){
                System.out.println("He is teeneger.");
            }

            }
            else{
                if(age>50 && age<80){
                    System.out.println("He is old enough.");

                }
                else{

                    System.out.println("He is dying.");
                }
            }
        
        obj.close();

    }
}
