import java.util.Scanner;
public class SalaryTax {
    public static void main(String[] args) {
        int Sal;
        System.out.print("Enter your Salary : ");
        Scanner obj=new Scanner(System.in);
        Sal=obj.nextInt();
        if (Sal<=10000){
            System.out.println(Sal+"  "+"No Tax");
        }
        else if(Sal>10000 && Sal<=100000){
            double tax=Sal*0.1;
            System.out.println(Sal+" " +tax);
        }else{
           double tax=Sal*0.2;
            System.out.println(Sal+ " "+tax);
        }
        obj.close();

    }
}
