class V {
    void add(int... a ){//...=var-args method 
        int sum = 0;
        for(int b : a){  
            sum=sum+b ;
            
        }
         System.out.println("Sum of the numbers " + sum);
    }
}
class D {
   public static void main(String[]args ){
    V n = new V();
    n.add (10);
    n.add (10,20);
    n.add(10,20,30);
    n.add(10,20,30,40);
   }
}
