package Streams;

import java.util.List;
import java.util.Random;

public class CountElementsGreaterThanFifty {
    public static void main(String[] args) {
        List<Integer> nums = new Random().ints(10,20,100).boxed().toList();
        long count = nums.stream().filter(n -> n > 50).count();
        System.out.println(nums);
        System.out.println(count);
    }
}
