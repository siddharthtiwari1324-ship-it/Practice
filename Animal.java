abstract public class Animal{
    

   public  abstract void Sound();
   Animal(){
        System.out.println("All animals ...!");
    }
}
class Dog extends Animal {
    Dog(){
        super();
    }
    public void Sound(){
        System.out.println("Dog is barking");
    }
}
class Lion extends Animal {
    public void Sound(){
        System.out.println("Lion is roar");
    }
}
class Demo{
    public static void main(String[]args){
        Dog d  = new Dog();
        Lion l = new Lion();
        d.Sound();
        l.Sound();
    }
}