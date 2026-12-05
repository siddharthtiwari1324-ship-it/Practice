import java.util.Scanner;
public class CharacterUpperLowerCase {
    public static void main(String[] args) {
        char ch,ch2;//ch=character
        System.out.print("Enter Character : ");//ch=a
        Scanner obj = new Scanner (System.in);
        ch=obj.next().charAt(0);
        if(ch>='A'&& ch<='Z'){
         ch2=java.lang.Character.toLowerCase(ch);
         System.out.println("LowerCase : " + ch2);
        }else{
            ch2=java.lang.Character.toUpperCase(ch);//Uppercase =A
         System.out.println("Uppercase : " + ch2);

        }
     obj.close();
    }
}
