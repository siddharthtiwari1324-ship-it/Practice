import java.util.Scanner;
public class Assignment {
    public static  void main (String[] args){
        int z;
       System.out.println("Enter value");
       Scanner j = new Scanner (System.in);
       z=j.nextInt();
        System.out.println(z++);//12 (13)
       z+=10;
        System.out.println(z);//23
        z-=10;
        System.out.println(z);//13
        j.close();
        



    }
}
