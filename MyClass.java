package test;
public class MyClass{

    enum myChar{
        A,
        B
    }
    public static void main(String[] args){
        MyClass myclass = new MyClass();
        myclass.ifElseCheck();
        myclass.forLoopCheck();
        myclass.forEachLoopCheck();
        myclass.whileLoopCheck();
        myclass.switchCheck();
    }
    public void ifElseCheck(){
        boolean flag = false;
        if(flag){
            System.out.println("I'm in if ");
        }else{
            System.out.println("I'm in else");
        }
    }

    public void forLoopCheck(){
        for(int i = 0; i < 5; i++){
            System.out.println("i is " +i);
            if(i==3){
               continue;

            }
        }
    }
    public void forEachLoopCheck(){
        String[] myArray = {"a", "b", "c"};
        for(String str:myArray){
            System.out.println(str);
            if(str.equalsIgnoreCase("b")){
                continue;
            }
        }
    }
    public void whileLoopCheck() {
        int i = 12;
        while (i > 0) {
            System.out.println("i is " + i);
            i--;
            if(i==10){
                break;
            }
        }
    }
    public void switchCheck(){
        String str = "c";
        myChar nowChar= myChar.B;
        switch(nowChar){
            case A:
                System.out.println(nowChar);
                break;
            case B:
                System.out.println(nowChar);
                break;


        }
    }





}