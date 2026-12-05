
public class DifferentArrayPrint{
    public static void main(String[] args) {

        int a[]= new int [10];
        a[0]=10;
        a[1]=20;
        a[2]=30;
        a[3]=40;
        a[4]=40;
        a[5]=40;
        a[6]=40;
        a[7]=40;
        a[8]=40;
        a[9]=40;

         for(int b : a){
        System.out.println(b);
        }
/*
for(int i=0;i<10;i++){
    System.out.print(a[i] + " ");
} */

    }
}