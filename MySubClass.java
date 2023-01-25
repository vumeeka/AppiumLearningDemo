package test;

public class MySubClass extends MySuperClass{
    public MySubClass() {
        super("constructor string");
        System.out.println("sub class constructor");
    }

    public void subClassMethod(){
        System.out.println("sub class method");
    }
}
