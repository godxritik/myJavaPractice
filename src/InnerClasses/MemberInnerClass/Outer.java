package InnerClasses.MemberInnerClass;

public class Outer {
    int sum = 0;
    private int area = 220;

    class Inner{
        void printArea(){
            System.out.println("the area is : " + area);
        }

        int perimeter = 144;

    }
}
