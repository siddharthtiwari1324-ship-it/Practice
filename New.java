interface New {
    void show();
}
interface New2{
    void disp();
}
class C implements New,New2{
   public void show(){
    System.out.println("Interface A");
}
public void disp(){
    System.out.print("Interface B");
}
public static void main(String[] args ){
    C ref = new C();
    ref.show();
    ref.disp();
}
}
