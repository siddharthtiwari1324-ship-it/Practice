     public  class D {
    private int value ;
    public void setValue(int a )
    {
      value = a;
    }
    public int getValue()
    {
        return  ++value;
    }
}
class B {
    public static void main(String[]args)
    {
        D ref = new D();
        ref.setValue(12);
        System.out.print(ref.getValue());

    } 
}
