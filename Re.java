import java.util.Scanner;
public class Re {
    
    public static void main(String[]args){
        String r,r2;
        int l;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter String : ");
        r=scanner.nextLine();
        r2="";
        l=r.length();
        for (int i =l-1;i>=0;i--){
           r2= r2+r.charAt(i);
        }
        System.out.println(r2);
        scanner.close();
    }
}
