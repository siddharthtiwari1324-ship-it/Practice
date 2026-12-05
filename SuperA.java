//parameterised Contructor you have to give super keyword to execute the program 
public class SuperA {
   SuperA(int a){
    System.out.println("Hello Fries" + a);
   }
}
class B extends SuperA{
   
    B(){
       super(100);

    System.out.println("I am going to eat you.");
    }
}
class Demo{
    public static void main(String [] args){
        @SuppressWarnings("unused")
        B ref = new B();
       
    }
}