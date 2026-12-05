import java.util.Scanner;
public class Leap {
    public static void main(String[] args) {
        int year;
        System.out.println("Enter Year");
        Scanner t = new Scanner (System.in);
        year=t.nextInt();
        if(year%4==0&&year%100!=0||year%400==0){
            System.out.println("It is a Leap year");
        }
        else {
            System.out.println("Year is not a leap year");
        }
        t.close();
    }
}
