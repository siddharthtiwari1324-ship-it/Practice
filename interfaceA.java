 interface interfaceA  {
    void A1();
    void A2();
    default void A3(){
        System.out.println("May or may not implements in class");
    }
}
class B implements interfaceA {
    public void A1(){
        System.out.println("B void A1");
    }
    public void A2(){
        System.out.println("B void A2");
    }
}
class C implements interfaceA {
    public void A1(){
        System.out.println("C void A1");
    }
    public void A2(){
        System.out.println("C void A2");
    }
    public void A3(){
        System.out.println("I am gonna Show u how great i am.");
    }
}
class D implements interfaceA {
    public void A1(){
        System.out.println("D void A1");
    }
    public void A2(){
        System.out.println("D void A2");
    }

public static void main(String[] args){
    B in = new B ();
    in.A1();
    in.A2();
    in.A3();
    
    C i = new C ();
    i.A1();
    i.A2();
    i.A3();

    D n = new D ();
    n.A1();
    n.A2();
   }
}
