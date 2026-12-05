public class Recursion {

    public static void main(String[] args) {
        Recursion obj = new Recursion ();
        int a = obj.Sum(3 );
        System.out.println("The sum of first N Natural numbers is : "+ a );
        
    }
     int Sum(int b){
        if(b>0){
            return b + Sum(b-1);
        }
        else{
            return 0;
        }
     }

    
}
