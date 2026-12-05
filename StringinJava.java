public class StringinJava {
    public static void main(String[] args) {
        String A = "Siddharth";//literal String
        System.out.println(A);
        String B = "Siddharth";//literal String
        System.out.println(B);
        //A.concat("  Tiwari ");beecause it is immutable means does not change the string
      A=  A.concat(" Tiwari ");//this is done by forcefully adding A by this it happens otherwise string are immutables
      System.out.println(A);

    }
}
