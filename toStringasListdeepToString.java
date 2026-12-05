import java.util.Arrays;
public class toStringasListdeepToString {
    public static void main(String[] args) {
        String a[]={"Learn", "Coding","Important","Education","Keypoints"};
        System.out.println("toString(): "+Arrays.toString(a));
        System.out.println("asList() :"+Arrays.asList(a));

      int arr [][]={{12,13},{17,19}};
      System.out.println("deepToString :"+Arrays.deepToString(arr));

    }
}
