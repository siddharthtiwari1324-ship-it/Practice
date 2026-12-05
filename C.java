public class C {
    static int b = 20;
    void show(){
        int c = 20;
        System.out.println(b+ " " + c);
        b++;c++;

    }
    
    public static  void main (String[] args) {
        C t = new C();
        t.show();
        t.show();


        


        
    }
}
