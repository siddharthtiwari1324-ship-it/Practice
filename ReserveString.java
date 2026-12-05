public class ReserveString {
    public static void main(String[] args) {
       /*  StringBuffer r = new StringBuffer("The World Is Yours");
        System.out.println(r.reverse());
         StringBuilder r = new StringBuilder("The World Is Yours");
        System.out.println(r.reverse());*/
        int  l;
        String r = "JAVA CODING";
        String r2 ="";
        l=r.length();
        for(int i = l-1;i>=0;i--){
        r2=r2+r.charAt(i);
        }
        System.out.println(r);
        System.out.println(r2);
    }
}
