/*public class thisA {
    void fun(){
        System.out.println(this);
    }
    public static void main(String[] args) {
        thisA ref = new thisA();
        System.out.println(ref);
        ref.fun();
    }
}
    public class thisA{
    int a ;
   thisA(int a){
        this.a=a;
    }
    void Show(){
        System.out.println(a);
    }
    public static void main(String[] args) {
        thisA ref = new thisA(100);
        ref.Show();
        }
}

public class thisA{
    thisA(){
        System.out.println("Learn Coding ");
    }
    thisA(int a ){
       // this();
         System.out.println(a);
    }
    public static void main(String[]args){
        thisA ref = new thisA(100);
    }
}
*/
public class thisA{
    thisA(){
    this(1234);
    }
    thisA(int a ){
        System.out.println(a);
    }
    public static void main(String []args){
        @SuppressWarnings("unused")
         thisA ref = new thisA();
    }
}