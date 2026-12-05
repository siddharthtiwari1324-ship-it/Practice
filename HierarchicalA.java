import java.util.Scanner;

class HierarchicalA {
    protected String name;

    public void displayName() {
        System.out.println("My name is : " + name);
    }
}

class B extends HierarchicalA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        B ref = new B();

        System.out.print("Enter your name : ");
        ref.name = scanner.nextLine();

        ref.displayName();
        scanner.close();
    }
}

class C extends HierarchicalA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        C ref = new C();

        System.out.print("Enter your name : ");
        ref.name = scanner.nextLine();

        ref.displayName();
        scanner.close();
    }
}