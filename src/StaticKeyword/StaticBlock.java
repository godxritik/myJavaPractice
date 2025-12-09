package StaticKeyword;

public class StaticBlock {

    static {
        System.out.println("hello from static block");
    }

    static int val = 34;

    static void display(){
        System.out.println("this is a static method in StaticBlock.java");
    }

    int sum;

    public StaticBlock(int sum){
        this.sum = sum;
    }

}
