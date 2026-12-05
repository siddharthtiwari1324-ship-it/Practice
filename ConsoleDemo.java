import java.io.*;
public class ConsoleDemo {
    public static void main(String[] args) {
        String str;
        char ch[];

        Console ref = System.console();
        System.out.print("Enter Username : ");
        str =ref.readLine();
        System.out.print("Enter password : ");
        ch = ref.readPassword();
        String a = String.valueOf(ch);
        System.out.println("Username : " + str);
        System.out.println("Password : " + a);
  
    }
}
