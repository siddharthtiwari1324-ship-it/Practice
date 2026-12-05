interface Addd {
    void add();
}
interface Kunal extends Addd{
    void sub();
}
class C implements Kunal{
        public void add (){
            int a =10;
            int b = 20;
            int c = a + b ;
            System.out.println("Addition " + c);
        }
        public void sub (){
            int a=20 ;
            int b =10;
            int c = a - b ;
            System.out.println("Subtraction " + c);
            
    }
    
} 
class Demo{
    public static void main(String[] args){
        Kunal k = new C();
        k.add();
        k.sub();
    }
}
