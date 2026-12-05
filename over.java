public class over {
    void show(){
     System.out.print("SUper");
    }
}
class B extends over{
    @Override
   void show(){
    System.out.print("Sub");
   }
     void disp(){
     System.out.print("SUper");
    }
}
class S {
    public static void main(String[]args ){
     B e = new B();
     e.show();e.disp();
    }
}
