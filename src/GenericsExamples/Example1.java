package GenericsExamples;

import java.util.ArrayList;

public class Example1 {

//    below code throws ClassCastException because we are trying to typecast Object into string means from parent to child
//    This code has 3 problems
//        1. No type safety
//        2. Manual casting
//        3. No compile time checking


    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        list.add("ritik");
        list.add(34);
        list.add(true);

        String str1 = (String) list.get(0);
        String str2 = (String) list.get(1);
    }
}
