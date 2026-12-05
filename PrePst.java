/*public class PrePst {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(a);//10
       
        System.out.println("Pre Increment");
        System.out.println(a++);//10 11
        System.out.println(++a);//12

}
}*/
/*public class PrePst{
    public static void main(String [] args){
        int a =10;
        System.out.println(a);//10
        System.out.println("PrePost Increment");
        System.out.println(a++);// output 10 but the value of a is 11
        System.out.println(a++);// output 11 current value of a is 12
                System.out.println("PrePost Decrement");
                        System.out.println(--a);//output 11 

                                System.out.println(--a);//output is 10 but value of a is 10
                                System.out.print(a);//10(10)


    }
}*/
import java.util.Scanner;
public class PrePst{
    public static void main(String[] args) {
        int a;
        System.out.println("Enter number ");
        Scanner onj= new Scanner(System.in);
        a=onj.nextInt();
        System.out.println(a++);//11
        System.out.println(++a);//13
        System.out.println(--a);//12
        System.out.println(a--);//12
        System.out.println(a);//11

        onj.close();




        
    }
}