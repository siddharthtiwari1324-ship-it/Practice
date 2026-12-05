import java.util.Scanner;
class Power{
    public static void main(String args []){
        int  n,p,i,r=1;
        System.out.print("Enter a : ");
        Scanner u = new Scanner (System.in);
            n=u.nextInt();
            System.out.print("Enter p : ");
            p=u.nextInt();
            for(i=1;i<=p;i++){
                r=r*n;//r=result
            }
            System.out.print("The Power is : " + r);
            
            u.close();

    }

}
