import java.util.Scanner;
interface Client {
    void input();//public+ abstract
    void output();//public + abstract
}
class Raju implements Client{
    String name;
    double sal;
   public void input(){
        Scanner ref = new Scanner(System.in);
        System.out.print("Enter Username : ");
        
        name = ref.nextLine();
       System.out.println("Enter Salary : ");
        sal = ref.nextDouble();
        ref.close();
    }
   public void output(){
        System.out.println(name +" " +sal);
    }
   public static void main(String[] args){
    Client r = new Raju ();
    r.input();
    r.output();

   }
}