public class Main {
    static int a = 10;
    void main(){
        int bn = 10;
        System.out.println(a + " " + bn);
        a++;bn++;

    }
    public static void main(String[] args) {
        Main ref = new Main();
        ref.main();
        ref.main();
    }
}
