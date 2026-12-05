interface  Coding {
    void webDesign();
    void webDevelope();
}
abstract class Rajtech implements Coding{
  public  void webDesign(){
        System.out.println("Green,Top menu,three button ");
    }
}
class Rahultech extends Rajtech{
    public void webDevelope () {
        
        System.out.println("CSS,Javascript,HTML");
    }
    public static void main(String[]args){
        Rahultech r = new Rahultech();
        r.webDevelope();
        r.webDesign();
    }
    
}
