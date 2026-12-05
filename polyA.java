/*public class polyA {
    void add (){
        int a =10, b =9;
        int c = a + b;
        System.out.println(c);
    }
    void add (int x ,int y){
       
        int c = x + y;
        System.out.println(c);
    }
    void add (int x,double y){
        
        double c = x + y;
        System.out.println(c);
    }
    public static void main(String[]args){
        polyA ref = new polyA();
        ref.add();
        ref.add(123,123);
        ref.add(13,12.21);

    }
}
    */
   public class polyA {
    int add (){
        int a =12; int b =34;
      int   c = a + b;
        return c;
    }
    void add (int x ,int y){
       
        int c = x + y;
        System.out.println(c);
    }
    void add (int x,double y){
        
        double c = x + y;
        System.out.println(c);
    }
    public static void main(String[]args){
        polyA ref = new polyA();
       int add = ref.add();
       System.out.println(add);
        ref.add(123,123);
        ref.add(13,12.21);

    }
}

