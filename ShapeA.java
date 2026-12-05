/*public class ShapeA {
    void draw(){
        System.out.println("Can't say the shape.");
    }
}
class B extends ShapeA{
    void draw(){
    System.out.println("It's a square.");
}
}
class Demo{
    public static void main(String [] args ){
    ShapeA ref = new B ();
    ref.draw();

}
}
public class ShapeA {
    void draw(){
        System.out.println("Can't say the shape.");
    }
}
class B extends ShapeA{
    void draw(){
    System.out.println("It's a square.");
}
}
class Demo{
    public static void main(String [] args ){
    ShapeA ref = new B ();
    ref.draw();
    
}
}*/
public class ShapeA {
    void draw(){
        System.out.println("Can't say the shape.");
    }
}
class B extends ShapeA{
   @Override
    void draw(){
        super.draw();
    System.out.println("It's a square.");
}
}
class Demo{
    public static void main(String [] args ){
    ShapeA ref = new B ();
    ref.draw();
    
}
}