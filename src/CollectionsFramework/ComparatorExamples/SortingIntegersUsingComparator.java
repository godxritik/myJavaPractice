package CollectionsFramework.ComparatorExamples;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class MyComparator1 implements Comparator<Integer> {

    @Override
    public int compare(Integer o1, Integer o2){
        return o1 - o2;
    }
    // o1  o2
    // 5  3
}

public class SortingIntegersUsingComparator {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(3);
        list.add(9);
        list.add(1);

        list.sort(new MyComparator1());

        System.out.println(list);

    }
}
