import java.util.Arrays;
public class equalsto {
    public static void main(String[] args) {
        int a []={1,2,3,4,5};
        int b []={1,2,3,4,5};
        /*if(a==b){
     System.out.println("Both are equals ");
        }
        else{
             System.out.println("Both are not equals ");
        }// Output comes both are not equals because == only sees reference variable not data ;
             */
            if(Arrays.equals(a,b)){
     System.out.println("Both are equals ");
        }
        else{
             System.out.println("Both are not equals ");//Output comes both are equals because equals()only sees data not reference variable  ;
        }
    }
}
