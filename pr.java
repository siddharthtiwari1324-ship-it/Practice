public class pr{
    pr(){ 
        System.out.print("Hey ");

    }
}
class B extends pr{
    B(){
        //space for super 
        System.out.println("MA MUMMIES ");
    }
}
class De{
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        B ref = new B();

    }
}