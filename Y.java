/*import java.util.Scanner;
public class Y {
    public static void main (String [] args ) {
        int a;
        System.out.println("Entry Data");
        Scanner obj =new Scanner(System.in);
        a=obj.nextInt();
        System.out.println("Get Data " + a);
    }
}*/
import java.util.Scanner;
public class Y {
    public static void main (String []args) {
        String a;
        String v;
        System.out.println("Entry Name");
        Scanner r = new Scanner (System.in);
        a=r.nextLine();
        v=r.nextLine();
        System.out.println("Get Name : " + a + " " +v);
        r.close();
    }
}


