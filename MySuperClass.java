package test;

public class MySuperClass {
    String superStr = "super class string";

    public MySuperClass(String constructorStr){
        System.out.println("super clas constructor");
        System.out.println( constructorStr);
    }
    public void superClassMethod(){
        System.out.println("superclass method");
    }
}
