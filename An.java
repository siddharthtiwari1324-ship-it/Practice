 /*interface An {
    default void call(){
        add(10,20);
    }
    private void add(int x,int y){
       System.out.println("Sum of the numbers is " + (x+y));
    }
}
class W implements An{
    void sub(int x,int y){
       System.out.print("Sub of the numbers is " + (x+y)); 
    }
}
class D{
    public static void main(String[]args ){
        
        W n = new W ();
        n.call();
        n.sub(100,20);
    }
}
*/
 interface An {
    public static void call(){
        add(10,20);
    }
    private static void add(int x,int y){
       System.out.println("Sum of the numbers is " + (x+y));
    }
}
class W implements An{
    void sub(int x,int y){
       System.out.print("Sub of the numbers is " + (x+y)); 
    }
}
class D{
    public static void main(String[]args ){
         An.call();
        W n = new W ();
       
        n.sub(100,20);
    }
}
