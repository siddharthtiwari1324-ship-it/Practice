import java.util.Scanner;
public class DayOfWeekend {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter n for day : ");
        Scanner obj = new Scanner(System.in);
        n=obj.nextInt();
        switch(n){
            case 1 : System.out.println("Monday");
            break;
            case 2 : System.out.print("Tuesday");
            break;
            case 3 : System.out.print("Wednesday");
            break;
            case 4 : System.out.print("Thursday");
            break;
            case 5 : System.out.print("Friday");
            break;
            case 6 : System.out.print("Saturday");
            break;
            case 7 : System.out.print("Sunday");
            break;
            default : System.out.print("Invalid Error");

        }
         obj.close();
    }
}
