public class Co {
    Co show(){
      System.out.print("Hello");
      return this;
    }
}
class b extends Co {
    @Override
   b show(){
    super.show();
    System.out.print("Cucumber");
    return new b() ;//this = new b ()
   }
}
class Demo{
public static void main (String []args ){
    b B = new b();
    B.show();
}
}