package CollectionsFramework.ArrayListPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraylistDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(6);
        list.add(4);
        list.add(5);
        list.add(3);

        System.out.println("Original list : " + list);
        list.sort((a,b) -> a-b);
        System.out.println("Modified list : " + list);

        List<Integer> list2 = Arrays.asList(8,0,10,9,7,11,13,12);
        list.addAll(list2);
        System.out.println(list);
        list.sort((a,b)-> b-a);
        System.out.println(list);
    }
}
