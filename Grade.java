import java.util.Scanner;
public class Grade {
    public static void main(String[]args){
        int marks;
        System.out.println("Enter marks");
        Scanner t = new Scanner (System.in);
        marks=t.nextInt();
        if (marks>=90){
            System.out.println("Grade A");
        }


        else if (marks<90&&marks>=75){
            System.out.print("Grade B");

        }
        else if(marks<75&& marks>60) {
            System.out.println("Grade C");
        }
        else if(marks<=60&&marks>=45){
            System.out.println("Grade D");
        }
        else {
            System.out.println("Grade E");
        }
        t.close();

    }

}
