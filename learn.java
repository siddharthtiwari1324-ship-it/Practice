interface learn {
    
    public static void show(){
        System.out.println("I will make it.");
    }

}
class d implements learn {
    
    public void show(){
     System.out.println("I promise myself.");
    }
    public static void main(String[]args){
        learn.show();
    
    d n = new d ();
    n.show();
}

}