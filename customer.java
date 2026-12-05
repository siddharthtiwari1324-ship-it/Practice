interface  customer {
    int amount = 5 ;//final
    void Purchase();
}
class Seller implements customer{
   public void Purchase(){

        System.out.println("Raj needs " + amount + " kg rice");
    }
}
class Demo{
    public static void main(String[]args ){
        customer c = new Seller ();
        c.Purchase();
         System.out.println(customer.amount);//static
    }
}
