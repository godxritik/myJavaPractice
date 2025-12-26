package Streams;

import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class SortIntegers {
    public static void main(String[] args) {
        List<Integer> nums = new Random().ints(20,10,60).boxed().toList();

        System.out.println("before sorting");
        System.out.println(nums);
        List<Integer> sortedList = nums.stream().sorted().toList();
        System.out.println("---Ascending---");
        System.out.println(sortedList);

        System.out.println("---Descending---");
        List<Integer> reversedOrder = nums.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(reversedOrder);
    }
}
