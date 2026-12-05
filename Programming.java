abstract public class Programming {
    public abstract void Developers();
     public abstract void Rank();
}
 abstract class Java extends Programming {
    
    public void Rank(){
        System.out.println("2nd ");
    }
}
 class HTML extends Java  {
    public void Developers(){
        System.out.println("Tim Berners Lee ");
    }
}
class Demo{
    public static void main(String[] args ){
        Programming P = new HTML ();
        P.Developers();
        P.Rank();
       
    }
}
