
import java.util.Scanner;
public class ElseIf {
    public static void main(String[] args) {
        int marks;
        System.out.println("Enter your marks");
        Scanner obj = new Scanner(System.in);
        marks=obj.nextInt();
        if(marks<90 && marks>80){
            System.out.println("He is the topper of the class");

        } else if (marks<80&&marks>=60){
            System.out.println("He is good student");
        }else if (marks<60 &&marks>=40){
            System.out.print("He is an aveage student");
        }
        else{
            System.out.print("He is no good at study");
        }
        obj.close();

    }
}
