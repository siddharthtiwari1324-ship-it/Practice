import java.util.Scanner;
public class All {
    public static void main(String[] args) {
        char ch;
        System.out.print("Enter Your Character : ");
        Scanner obj = new Scanner(System.in);
        ch=obj.next().charAt(0);
        if(ch=='a'|| ch=='e' ||ch == 'i' || ch == 'o' || ch == 'u'||ch=='A'|| ch=='E' ||ch == 'I' || ch == 'O' || ch == 'U'){
            System.out.println("Vowel");

        }else{
            System.out.println("Consonant");

        }
        obj.close();

    }
}
