public class Compression {
    public static void main(String[] args) {
       /*  String a = "Lion";
       // String b = "Lion";//True
       String b = "LION";//false
        if (a == b){
        System.out.println("True");
        }
        else{
            System.out.println("False");
        }*/

      String a = new String  ("Lion");
       String b = new String ("LION") ;//false
        if (a.equals(b)){
        System.out.println("True");
        }
        else{
            System.out.println("False");
        }

    }
}
