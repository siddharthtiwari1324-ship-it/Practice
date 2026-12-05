import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        int year;
        System.out.println("Enter Year");
        Scanner obj=new Scanner (System.in);
        year=obj.nextInt();
        if(year%4==0&&year%100!=0||year%400==0){
            System.out.print("Year is leap.");
        }else{
            System.out.println("Year is not Leap");
        }
        obj.close();


    }
}
