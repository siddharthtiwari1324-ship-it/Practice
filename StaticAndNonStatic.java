public class StaticAndNonStatic {
     int a = 10;
        static int b = 20;
    public static void main(String[] args) {
       
        StaticAndNonStatic r = new StaticAndNonStatic ();
       r.Disp();
       StaticAndNonStatic.Show();
        
    }
   static void  Show(){
        System.out.println("Show() "  + b );
    }
    void Disp(){
         System.out.println("Disp(() " + a + " " + b );
    }
}
